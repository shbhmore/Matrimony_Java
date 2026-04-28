package in.samthecoder.matrimonial.model;

import in.samthecoder.matrimonial.model.personal.EducationDetails;
import in.samthecoder.matrimonial.model.profession.ProfessionDetails;
import in.samthecoder.matrimonial.model.biodata.*;
import in.samthecoder.matrimonial.model.personal.Contact;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "biodata")
public class BiodataResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long biodataId;

    @Column(unique = true, nullable = false)
    private String publicId = UUID.randomUUID().toString();

    private Boolean isPrivate = false;

    @OneToOne(fetch = FetchType.EAGER, optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "personal_info_id")
    private PersonalInfo personalInfo;

    @OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "astro_info_id")
    private AstroInfo astroInfo;

    @OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "education_details_id")
    private EducationDetails educationDetails;

    @OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "family_details_id")
    private FamilyDetails familyDetails;

    @OneToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "profession_id")
    private ProfessionDetails professionDetails;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "biodata_other_details", joinColumns = @JoinColumn(name = "biodata_id"))
    @MapKeyColumn(name = "detail_key")
    @Column(name = "detail_value")
    private Map<String, String> otherDetails;

    private String expectations;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "biodata_contacts",
            joinColumns = @JoinColumn(name = "biodata_id")
    )
    private List<Contact> contactList;

    @Transient
    private double matchScore;
}
