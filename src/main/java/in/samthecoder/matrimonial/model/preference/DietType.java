package in.samthecoder.matrimonial.model.preference;

public enum DietType {
    VEGETARIAN("No meat, no eggs"),
    EGGETARIAN("No meat, eats eggs"),
    NON_VEGETARIAN("Eats meat and eggs"),
    VEGAN("No meat, eggs or dairy");

    private final String label;

    DietType(String label){
        this.label=label;
    }

    public String getLabel() {
        return label;
    }
}
