public class Bil extends VägFordon {
     private int sittplatser;

    public Bil(String reg_nr, String ägare, String färg, double vikt, int sittplatser) {
        super(reg_nr, ägare, färg, vikt);
        if (sittplatser <= 0) {
            throw new IllegalArgumentException("Antalet sittplatser måste vara större än 0");
        }
        this.sittplatser = sittplatser;
    }

    public int getSittplatser() {
        return sittplatser;
    }
    
    public String toString() {
        return super.toString() + ", Typ: Bil, Sittplatser: " + sittplatser;
    }

}
