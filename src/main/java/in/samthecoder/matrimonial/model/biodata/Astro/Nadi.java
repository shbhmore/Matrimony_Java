package in.samthecoder.matrimonial.model.biodata.Astro;

public enum Nadi {
    ADI("Adi"),
    MADHY("Madhy"),
    ANTARY("Antary") ;

    private final String nadi;

    Nadi(String label){
        this.nadi=label;
    }

    public String getNadi() {
        return nadi;
    }
}
