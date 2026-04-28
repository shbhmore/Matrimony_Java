package in.samthecoder.matrimonial.model.personal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.Period;

@Getter
@Setter
@Entity
@Table(name = "person")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personId;

    private String firstName;
    private String lastName;
    private LocalDate dob;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String fatherName;
    private String motherName;

    private String mobileNumber;
    private String email;

    @Column(length = 500)
    private String currentAddress;
    @Column(length = 500)
    private String permanentAddress;

    private String occupation;
    private String organization;

    @Transient
    public int getAge() {
        if (this.dob == null) return 0;
        return Period.between(this.dob, LocalDate.now()).getYears();
    }
}