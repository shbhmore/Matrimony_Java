package in.samthecoder.matrimonial.services;

import in.samthecoder.matrimonial.dto.SearchCriteria;
import in.samthecoder.matrimonial.model.*;
import in.samthecoder.matrimonial.model.biodata.AstroInfo;
import in.samthecoder.matrimonial.model.biodata.FamilyDetails;
import in.samthecoder.matrimonial.model.biodata.PersonalInfo;
import in.samthecoder.matrimonial.model.context.User;
import in.samthecoder.matrimonial.model.personal.*;
import in.samthecoder.matrimonial.model.preference.PartnerPreference;
import in.samthecoder.matrimonial.model.profession.ProfessionDetails;
import in.samthecoder.matrimonial.repository.*;
import in.samthecoder.matrimonial.specification.BiodataSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BiodataServiceImpl implements BiodataService {

    private final BiodataRepository biodataRepository;
    private final PersonRepository personRepository;
    private final PartnerPreferenceRepository preferenceRepo;
    private final UserRepository userRepository;

    @Override
    public BiodataResponse saveOrUpdate(BiodataRequest request) {
        Person person = personRepository.findById(request.getPersonId())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + request.getPersonId()));

        BiodataResponse biodata = biodataRepository.findByPersonId(person.getPersonId())
                .orElseGet(() -> {
                    BiodataResponse newBio = new BiodataResponse();
                    newBio.setPersonalInfo(new PersonalInfo());
                    newBio.setProfessionDetails(new ProfessionDetails());
                    newBio.setAstroInfo(new AstroInfo());
                    newBio.setEducationDetails(new EducationDetails());
                    newBio.setFamilyDetails(new FamilyDetails());
                    return newBio;
                });

        PersonalInfo info = biodata.getPersonalInfo();
        info.setPerson(person);
        info.setHeight(request.getHeightCm());
        info.setMaritalStatus(request.getMaritalStatus());
        info.setDietType(request.getDietType());

        ProfessionDetails prof = biodata.getProfessionDetails();
        prof.setOccupation(request.getOccupation());
        prof.setCompanyName(request.getCompanyName());
        prof.setMinRangeAnnualIncome(request.getAnnualIncomeLPA());

        biodata.setExpectations(request.getExpectations());

        return biodataRepository.save(biodata);
    }

    @Transactional(readOnly = true)
    @Override
    public BiodataResponse getProfileByUser(Authentication authentication) {
        String email = authentication.getName();
        User currentUser = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));
        return biodataRepository.findByIdWithAllDetails(currentUser.getUserId())
                .orElseThrow(() -> new RuntimeException("Profile not found for ID: " + currentUser.getUserId()));
    }


    @Override
    @Transactional(readOnly = true)
    public Page<BiodataResponse> searchProfiles(SearchCriteria criteria, Pageable pageable) {
        return biodataRepository.findAll(BiodataSpecifications.getByCriteria(criteria), pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BiodataResponse> getTopMatchesForUser(Long currentUserId) {
        // 1. Fetch preferences
        PartnerPreference pref = preferenceRepo.findByPersonId(currentUserId)
                .orElseThrow(() -> new RuntimeException("Please set your partner preferences first."));

        // 2. Build Criteria
        SearchCriteria criteria = new SearchCriteria();
        criteria.setGender(pref.getPreferredGender());
        criteria.setMinAge(pref.getMinAge());
        criteria.setMaxAge(pref.getMaxAge());
        criteria.setAnnualIncome(pref.getAnnualIncome());

        // 3. Fetch potential matches
        List<BiodataResponse> potentialMatches = biodataRepository.findAll(BiodataSpecifications.getByCriteria(criteria));

        // 4. Calculate and set scores, filtering out the current user
        List<BiodataResponse> scoredList = new ArrayList<>();
        for (BiodataResponse match : potentialMatches) {
            if (!match.getPersonalInfo().getPerson().getPersonId().equals(currentUserId)) {
                double score = calculateScore(match, pref);
                match.setMatchScore(score); // Crucial for React frontend
                scoredList.add(match);
            }
        }

        // 5. Sort by score descending and return top 10
        return scoredList.stream()
                .sorted((a, b) -> Double.compare(b.getMatchScore(), a.getMatchScore()))
                .limit(10)
                .collect(Collectors.toList());
    }

    private double calculateScore(BiodataResponse match, PartnerPreference pref) {
        double totalScore = 0;

        // 1. AGE COMPARISON (20 Points)
        LocalDate dob = match.getPersonalInfo().getPerson().getDob();
        int age = (dob != null) ? Period.between(dob, LocalDate.now()).getYears() : 0;

        if (age >= pref.getMinAge() && age <= pref.getMaxAge()) {
            totalScore += 20;
        } else {
            // Strict: 0 points if outside Sam's 22-28 range
            totalScore += 0;
        }

        // 2. INCOME COMPARISON (20 Points)
        double matchIncome = match.getProfessionDetails().getMinRangeAnnualIncome();
        if (matchIncome >= pref.getAnnualIncome()) {
            totalScore += 20;
        } else {
            // Partial points if they earn at least 70% of what Sam wants
            if (matchIncome >= (pref.getAnnualIncome() * 0.7)) {
                totalScore += 10;
            }
        }

        // 3. GOTRA / ASTRO MATCH (20 Points)
        // Let's assume Sam (Kashyap) prefers someone NOT from his own Gotra (Common in many cultures)
        // Or simply give points for having a highly compatible Gotra record
        String samGotra = "KASHYAP";
        String matchGotra = match.getAstroInfo().getGotra().toString();

        if (!matchGotra.equalsIgnoreCase(samGotra)) {
            totalScore += 20; // Points for Gotra compatibility (Non-same Gotra)
        } else {
            totalScore += 5; // Penalty for same Gotra
        }

        // 4. HEIGHT COMPATIBILITY (20 Points)
        // Sam is 180cm. He likely prefers a partner above 158cm (5'2")
        Double matchHeight = match.getPersonalInfo().getHeight();
        if (matchHeight != null && matchHeight >= 158.0) {
            totalScore += 20;
        } else if (matchHeight != null && matchHeight >= 150.0) {
            totalScore += 10; // Shorter height gets partial points
        }

        // 5. OCCUPATION ALIGNMENT (20 Points)
        // Sam is a Dev. Let's check if the match is also in Tech/Engineering
        String job = match.getProfessionDetails().getOccupation().toLowerCase();
        if (job.contains("engineer") || job.contains("software") || job.contains("dev")) {
            totalScore += 20;
        } else {
            totalScore += 10; // Other professional jobs get base points
        }

        return totalScore;
    }
    @Override
    public int calculateCompletionScore(Long biodataId) {
        BiodataResponse b = biodataRepository.findById(biodataId)
                .orElseThrow(() -> new RuntimeException("Biodata not found"));

        int score = 0;
        if (b.getPersonalInfo() != null && b.getPersonalInfo().getHeight() != null) score += 20;
        if (b.getProfessionDetails() != null && b.getProfessionDetails().getOccupation() != null) score += 20;
        if (b.getAstroInfo() != null && b.getAstroInfo().getGotra() != null) score += 20;
        if (b.getEducationDetails() != null) score += 20;
        if (b.getFamilyDetails() != null && b.getFamilyDetails().getFather() != null) score += 20;

        return score;
    }

    @Override
    public void updatePrivacyStatus(Long biodataId, boolean isPrivate) {
        biodataRepository.updatePrivacyStatus(biodataId, isPrivate);
    }
}