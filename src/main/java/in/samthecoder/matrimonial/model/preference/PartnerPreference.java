package in.samthecoder.matrimonial.model.preference;

import in.samthecoder.matrimonial.model.personal.Gender;
import in.samthecoder.matrimonial.model.personal.MaritalStatus;
import in.samthecoder.matrimonial.model.personal.Person;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "partner_preferences")
public class PartnerPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "preference_id")
    private Long preferenceId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", unique = true)
    private Person person;

    @Enumerated(EnumType.STRING)
    private Gender preferredGender;

    private Integer minAge;
    private Integer maxAge;

    private Double prefMinHeightCm;
    private Double prefMaxHeightCm;

    @ElementCollection(targetClass = MaritalStatus.class)
    @CollectionTable(name = "pref_marital_statuses", joinColumns = @JoinColumn(name = "preference_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "marital_status")
    private List<MaritalStatus> prefMaritalStatuses;

    private Double annualIncome;

    private String preferredReligion;
    private String preferredMotherTongue;
}