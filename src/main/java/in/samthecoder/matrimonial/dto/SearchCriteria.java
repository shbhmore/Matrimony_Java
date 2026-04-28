package in.samthecoder.matrimonial.dto;

import in.samthecoder.matrimonial.model.personal.*;
import in.samthecoder.matrimonial.model.preference.DietType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SearchCriteria {
    // Identity Filters
    private Gender gender;
    private Integer minAge;
    private Integer maxAge;

    // Physical Filters (Stored as CM for DB efficiency)
    private Double minHeight;
    private Double maxHeight;
    private SkinType skinType;

    // Professional Filters
    private EducationCategory educationCategory;
    private EducationLevel minEducationLevel;
    private String jobLocation;

    private Double annualIncome;

    // Metadata Filters
    private Boolean isVerifiedOnly;
    private Boolean isWithPhoto;

    private String motherTongue;
    private MaritalStatus maritalStatus;

    // Professional
    private String preferredCity;

    // Lifestyle
    private DietType diet;

    // Status
    private Boolean isManglik;
}
