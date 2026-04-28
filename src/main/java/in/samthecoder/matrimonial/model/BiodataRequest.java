package in.samthecoder.matrimonial.model;



import in.samthecoder.matrimonial.model.personal.MaritalStatus;
import in.samthecoder.matrimonial.model.personal.SkinType;
import in.samthecoder.matrimonial.model.profession.EmploymentStatus;
import in.samthecoder.matrimonial.model.profession.OccupationCategory;
import in.samthecoder.matrimonial.model.preference.DietType;
import lombok.Data;

import java.util.List;

@Data
public class BiodataRequest {

    // 1. Core Link
    private Long personId;

    // 2. Physical & Social (PersonalInfo)
    private Double heightCm;
    private Double weightKg;
    private SkinType skinType;
    private MaritalStatus maritalStatus;
    private DietType dietType;
    private String religion;
    private String caste;
    private String subCaste; // Added: Often required in matrimonial searches
    private String motherTongue;
    private Boolean isHandicapped; // Added: Important filter for many users

    // 3. Professional (ProfessionDetails)
    private String occupation;
    private String companyName;
    private OccupationCategory occupationCategory;
    private Double annualIncomeLPA;
    private String workLocation;
    private EmploymentStatus employmentStatus;

    // 4. Education (EducationDetails) - MISSING IN YOUR VERSION
    private String highestQualification;
    private String university;
    private String collegeName;
    private Integer passingYear;

    // 5. Family Details - MISSING IN YOUR VERSION
    private String fathersOccupation;
    private String mothersOccupation;
    private Integer numberOfBrothers;
    private Integer numberOfSisters;

    // 6. Astro Info - MISSING IN YOUR VERSION
    private String rashi;
    private String nakshatra;
    private String manglikStatus;
    private String placeOfBirth;
    private String timeOfBirth;

    // 7. Expectations & Preferences
    private String expectations; // Detailed text description
    private Double prefMinHeightCm; // Added: Structured expectations for matching
    private Double prefMaxHeightCm;
    private List<MaritalStatus> prefMaritalStatus;

    // 8. Media & Metadata
    private String bioSummary;
    private String profilePictureUrl;
    private List<String> additionalPhotos; // Added: Users usually want more than one photo
    private Boolean isHoroscopeMatchingRequired;
    private Boolean isPrivateProfile; // Added: Privacy toggle
}