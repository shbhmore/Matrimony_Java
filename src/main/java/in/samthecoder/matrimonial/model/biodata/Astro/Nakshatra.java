package in.samthecoder.matrimonial.model.biodata.Astro;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Nakshatra {
    ASHWINI("Ashvin"),
    BHARANI("Bharani"),
    KRITIKA("Kritika"),
    ROHINI("Rohini"),
    MRIGASHIRA("Mrigashira"),
    ARDRA("Ardra"),
    PUNARVASU("Punarvasu"),
    PUSHYA("Pushya"),
    ASHLESHA("Ashlesha"),
    MAGHA("Magha"),
    PURVA_PHALGUNI("Purva Phalguni"),
    UTTARA_PHALGUNI("Uttara Phalguni"),
    HASTA("Hast"),
    CHITRA("Chitra"),
    SWATI("Swati"),
    VISHAKHA("Vishakha"),
    ANURADHA("Anuradha"),
    JYESHTHA("Jyeshtha"),
    MULA("Mool"),
    PURVA_ASHADHA("Purva Ashadha"),
    UTTARA_ASHADHA("Uttara Ashadha"),
    SHRAVANA("Shravan"),
    DHANISHTHA("Dhanishtha"),
    SHATABHISHA("Shatabhisha"),
    PURVA_BHADRAPADA("Purva Bhadrapad"),
    UTTARA_BHADRAPADA("Uttara Bhadrapad"),
    REVATI("Revati");

    private final String label;

    Nakshatra(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }
}