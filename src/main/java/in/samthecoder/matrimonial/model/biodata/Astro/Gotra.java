package in.samthecoder.matrimonial.model.biodata.Astro;

public enum Gotra {
    KASHYAP("Kashyap"),
    ATRI("Atri"),
    VASHISTH("Vashishth"),
    VISHWAMITR("Vishwamitr"),
    GAUTAM("Gautam"),
    JAMADAGNI("Jamadagni"),
    BHARADWAJ("Bharadwaj"),
    AGASTY("Agasty"),
    BHRIGU("Bhrigu"),
    ANGIRAS("Angiras"),
    OTHER ("other");

    private final String displayName;

    Gotra(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
