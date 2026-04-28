package in.samthecoder.matrimonial.model.personal;

import jakarta.persistence.Transient;

public enum SkinType {
    VERY_FAIR("Very Fair", 5),
    FAIR("Fair", 4),
    WHEATISH("Wheatish", 3),
    LIGHT_BROWN("Light Brown", 2),
    BROWN("Brown", 1);

    private final String label;
    private final int fairnessIndex;

    SkinType(String label, int fairnessIndex) {
        this.label = label;
        this.fairnessIndex = fairnessIndex;
    }

    public String getLabel() { return label; }

    @Transient
    public int getFairnessIndex() { return fairnessIndex; }
}
