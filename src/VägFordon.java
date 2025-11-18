public class VägFordon {

    protected String reg_nr;
    protected String ägare;
    protected String färg;
    protected double vikt;

    public VägFordon(String reg_nr, String ägare, String färg, double vikt) {
        setRegNr(reg_nr);
        this.ägare = ägare;
        this.färg = färg;
        this.vikt = vikt;
}

 public String getRegNr() {
        return reg_nr;
    }

    public String getÄgare() {
        return ägare;
    }

    public String getFärg() {
        return färg;
    }

    public double getVikt() {
        return vikt;
    }

     public void setRegNr(String reg_nr) {
        if (!reg_nr.matches("[A-Za-z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("Felaktigt registreringsnummer! Exempel: ABC123");
        }
        this.reg_nr = reg_nr;
    }

    public String toString()
    {
        return "ägare: "+this.ägare+", regnr:"+this.reg_nr;
    }

}
