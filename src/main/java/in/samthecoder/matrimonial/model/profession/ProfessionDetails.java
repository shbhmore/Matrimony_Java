package in.samthecoder.matrimonial.model.profession;

import in.samthecoder.matrimonial.model.personal.Person;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "profession_details")
public class ProfessionDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long professionId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id")
    private Person person;

    private String occupation; // e.g., "Software Engineer"
    private String companyName;

    @Enumerated(EnumType.STRING)
    private OccupationCategory category; // e.g., IT, GOVT, MEDICAL, BUSINESS
    private String otherOccupation;

    private Double minRangeAnnualIncome;

    private String workLocation; // City or State

    @Enumerated(EnumType.STRING)
    private EmploymentStatus status; // e.g., FULL_TIME, CONTRACT, UNEMPLOYED

    @Transient
    public String getOtherOccupation(){
        return (this.otherOccupation!=null)?this.otherOccupation:null;
    }
}
