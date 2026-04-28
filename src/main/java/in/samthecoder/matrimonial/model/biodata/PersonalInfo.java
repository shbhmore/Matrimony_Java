package in.samthecoder.matrimonial.model.biodata;

import in.samthecoder.matrimonial.model.personal.MaritalStatus;
import in.samthecoder.matrimonial.model.personal.Person;
import in.samthecoder.matrimonial.model.personal.SkinType;

import in.samthecoder.matrimonial.model.preference.DietType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "personal_info")
public class PersonalInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personalInfoId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "person_id")
    private Person person;

    private LocalTime timeOfBirth;
    private String birthLocation;

    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    @NotNull(message = "Height is required")
    @Min(value = 70, message = "Invalid height")
    private Double height;

    @Enumerated(EnumType.STRING)
    private SkinType skinType;

    @Enumerated(EnumType.STRING)
    private DietType dietType;

    @Transient
    public int getFairnessIndicator() {
        return (this.skinType != null) ? this.skinType.getFairnessIndex() : 0;
    }

    @Transient
    public LocalDate getAlignedDob() {
        return (this.person != null) ? this.person.getDob() : null;
    }
}