package in.samthecoder.matrimonial.model.biodata;

import in.samthecoder.matrimonial.model.biodata.Astro.*;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name = "astro_data")
public class AstroInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long astroId;

    @Enumerated(EnumType.STRING)
    private Gotra gotra;
    private String customGotra;

    @Enumerated(EnumType.STRING)
    private Nakshatra nakshatra;
    @Enumerated(EnumType.STRING)
    private Rashi rashi;
    @Enumerated(EnumType.STRING)
    private Gan gan;

    private boolean isManglik;
}