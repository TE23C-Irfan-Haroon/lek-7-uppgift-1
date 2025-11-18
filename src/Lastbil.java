public class Lastbil extends VägFordon {
    private double lastkapacitet;

    public Lastbil(String reg_nr, String ägare, String färg, double vikt, double lastkapacitet) {
        super(reg_nr, ägare, färg, vikt);
        if (lastkapacitet <= 0) {
            throw new IllegalArgumentException("Lastkapacitet måste vara större än 0");
        }
        this.lastkapacitet = lastkapacitet;
    }

    public double getLastkapacitet() {
        return lastkapacitet;
    }

    public String toString() {
        return super.toString() + ", Typ: Lastbil, Lastkapacitet: " + lastkapacitet + " ton";
    }
}
