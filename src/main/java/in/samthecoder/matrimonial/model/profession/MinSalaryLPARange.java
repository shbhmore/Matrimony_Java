package in.samthecoder.matrimonial.model.profession;

public enum MinSalaryLPARange {
    LPA_3("3 LPA+", 3.0),
    LPA_5("5 LPA+", 5.0),
    LPA_10("10 LPA+", 10.0),
    LPA_12("12 LPA+", 12.0),
    LPA_15("15 LPA+", 15.0),
    LPA_18("18 LPA+", 18.0),
    LPA_20("20 LPA+", 20.0),
    LPA_25("25 LPA+", 25.0);

    private final String label;
    private final Double value;

    MinSalaryLPARange(String label, Double value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }
    public Double getValue() {
        return value;
    }

    public static MinSalaryLPARange fromValue(Double value) {
        for (MinSalaryLPARange range : values()) {
            if (Double.compare(range.value, value) == 0) {
                return range;
            }
        }
        return null;
    }
}