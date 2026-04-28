package in.samthecoder.matrimonial.model.biodata;

import in.samthecoder.matrimonial.model.personal.Person;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "family_details")
public class FamilyDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long familyDetailsId;

    // Direct parents
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "father_id")
    private Person father;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "mother_id")
    private Person mother;

    // Use @OneToMany for other entities instead of @ElementCollection
    @OneToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "family_siblings")
    private List<Person> siblings;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "family_maternal_uncles")
    private List<Person> maternalUncles;

    // Missing Big Data fields:
    private String familyValues; // e.g., Traditional, Moderate, Liberal
    private String familyStatus; // e.g., Middle Class, Upper Middle, Wealthy
}
