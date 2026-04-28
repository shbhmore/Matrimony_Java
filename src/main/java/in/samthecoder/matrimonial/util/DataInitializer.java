package in.samthecoder.matrimonial.util;

import in.samthecoder.matrimonial.model.*;
import in.samthecoder.matrimonial.model.biodata.Astro.Gotra;
import in.samthecoder.matrimonial.model.biodata.AstroInfo;
import in.samthecoder.matrimonial.model.biodata.FamilyDetails;
import in.samthecoder.matrimonial.model.biodata.PersonalInfo;
import in.samthecoder.matrimonial.model.personal.*;
import in.samthecoder.matrimonial.model.profession.*;
import in.samthecoder.matrimonial.model.preference.PartnerPreference;
import in.samthecoder.matrimonial.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;


@Component
@Profile("dev")
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final PersonRepository personRepo;
    private final BiodataRepository biodataRepo; // Assuming this saves BiodataResponse
    private final PartnerPreferenceRepository preferenceRepo;

    @Override
    @Transactional
    public void run(String... args) {
        if (personRepo.count() > 0) {
            log.info("Database already contains data. Skipping initialization.");
            return;
        }

        log.info(">>> Starting Fresh Data Initialization for Matrimonial App...");

        // 1. Create the Main User (Sam)
        Person sam = createPerson("Sam", "Coder", Gender.MALE, LocalDate.of(1995, 5, 20));

        // 2. Set Sam's Preferences (Looking for Female, 22-28, 5.0 LPA+)
        createPreference(sam, Gender.FEMALE, 22, 28, 5.0);

        // 3. Create Sam's own Profile (Essential for joins/matching logic)
        createFullProfileFromPerson(sam, 180.0, 10.0, Gotra.KASHYAP, "Senior Dev");

        // 4. Create Priya (The Perfect Match)
        // Age: 27 (1998), Height: 165, Salary: 8.0 (Matches Sam's > 5.0)
        createFullProfile("Priya", "Sharma", Gender.FEMALE, LocalDate.of(1998, 8, 15),
                165.0, 8.0, Gotra.KASHYAP);

        // 5. Create Anjali (The Salary/Age Mismatch)
        // Age: 38 (1988), Salary: 3.0 (Fails Sam's > 5.0)
        createFullProfile("Anjali", "Gupta", Gender.FEMALE, LocalDate.of(1988, 2, 10),
                160.0, 3.0, Gotra.BHARADWAJ);

        createFullProfile("Sharayu", "Gupta", Gender.FEMALE, LocalDate.of(2003, 2, 10),
                153.0, 15.0, Gotra.ATRI);
        createFullProfile("Anjali", "Sharma", Gender.FEMALE, LocalDate.of(1998, 12, 10),
                160.0, 30.0, Gotra.ANGIRAS);

        log.info(">>> Data Initialization Complete. Sam, Priya, and Anjali profiles created.");
    }

    private Person createPerson(String first, String last, Gender gender, LocalDate dob) {
        Person p = new Person();
        p.setFirstName(first);
        p.setLastName(last);
        p.setGender(gender);
        p.setDob(dob);
        return personRepo.save(p);
    }

    private void createPreference(Person p, Gender prefGender, int minAge, int maxAge, double minSalary) {
        PartnerPreference pref = new PartnerPreference();
        pref.setPerson(p);
        pref.setPreferredGender(prefGender);
        pref.setMinAge(minAge);
        pref.setMaxAge(maxAge);
        pref.setAnnualIncome(minSalary); // Double comparison
        pref.setPrefMaritalStatuses(List.of(MaritalStatus.NEVER_MARRIED));
        preferenceRepo.save(pref);
    }

    // Helper for creating profiles from scratch
    private void createFullProfile(String first, String last, Gender gender, LocalDate dob,
                                   Double height, double salary, Gotra gotra) {
        Person p = createPerson(first, last, gender, dob);
        createFullProfileFromPerson(p, height, salary, gotra, "Software Engineer");
    }

    // Core Logic to build the BiodataResponse tree
    private void createFullProfileFromPerson(Person p, Double height, double salary, Gotra gotra, String occ) {
        BiodataResponse bio = new BiodataResponse();

        // 1. Personal Info
        PersonalInfo info = new PersonalInfo();
        info.setPerson(p);
        info.setHeight(height);
        info.setMaritalStatus(MaritalStatus.NEVER_MARRIED);
        bio.setPersonalInfo(info);

        // 2. Profession (Using Double for salary to fix the Enum crash)
        ProfessionDetails prof = new ProfessionDetails();
        prof.setOccupation(occ);
        prof.setMinRangeAnnualIncome(salary);
        bio.setProfessionDetails(prof);

        // 3. Astro Info
        AstroInfo astro = new AstroInfo();
        astro.setGotra(gotra);
        astro.setManglik(false);
        bio.setAstroInfo(astro);

        // 4. Education
        EducationDetails edu = new EducationDetails();
        edu.setEducationCategory(EducationCategory.ENGINEERING);
        bio.setEducationDetails(edu);

        // 5. Family
        FamilyDetails fam = new FamilyDetails();
        Person father = new Person();
        father.setOccupation("Retired");
        fam.setFather(father);
        bio.setFamilyDetails(fam);

        // Settings
        bio.setExpectations("Compatible partner.");
        bio.setIsPrivate(false); // MUST be false for matches to appear

        biodataRepo.save(bio);
    }
}