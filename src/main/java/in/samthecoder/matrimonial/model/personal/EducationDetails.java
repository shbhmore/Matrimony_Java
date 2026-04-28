package in.samthecoder.matrimonial.model.personal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "education")
public class EducationDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long educationId;

    @Enumerated(EnumType.STRING)
    private EducationLevel educationLevel;

    @Enumerated(EnumType.STRING)
    private EducationCategory educationCategory;

    private String specialization;
    private String institutionName;
    private String boardOrUniversity;
    private Integer passingYear;

    private String scoreType;
    private Double score;

    private boolean isVerified = false;
    private String documentUrl;
}
