package in.samthecoder.matrimonial.model.personal;

public enum MaritalStatus {
    NEVER_MARRIED("Single / Unmarried"),
    AWAITING_DIVORCE("Legal process ongoing"),
    DIVORCED("Legally separated"),
    WIDOWED("Spouse deceased"),
    ANNULLED("Marriage declared void");

    private final String label;

    MaritalStatus(String label){
        this.label=label;
    }

    public String getLabel() {
        return label;
    }
}
