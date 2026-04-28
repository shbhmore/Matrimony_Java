package in.samthecoder.matrimonial.model.biodata.Astro;

import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum Rashi {
    MESH("Mesh", "Aries"),
    VRISHABH("Vrishabh", "Taurus"),
    MITHUN("Mithun", "Gemini"),
    KARK("Kark", "Cancer"),
    SIMH("Simh", "Leo"),
    KANYA("Kanya", "Virgo"),
    TULA("Tula", "Libra"),
    VRISHCHIK("Vrishchik", "Scorpio"),
    DHANU("Dhanu", "Sagittarius"),
    MAKAR("Makar", "Capricorn"),
    KUMBH("Kumbh", "Aquarius"),
    MEEN("Meen", "Pisces");

    private final String label;
    private final String englishName;

    Rashi(String label, String englishName) {
        this.label = label;
        this.englishName = englishName;
    }

    public String getLabel() {
        return label;
    }

    public String getEnglishName() {
        return englishName;
    }

}






