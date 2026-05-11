package priklady;

public class Slepice {
    private String jmeno;
    private int zasobaEnergie;

    public Slepice(){}
    public Slepice(String jmeno, int zasobaEnergie){
        this.jmeno = jmeno;
        this.zasobaEnergie = zasobaEnergie;
        this.zasobaEnergie = Math.max(0, zasobaEnergie);
    }
    public String getJmeno() {
        return this.jmeno;
    }
    public void setJmeno(String jmeno) {
        if (!jmeno.isEmpty()) {
            this.jmeno = jmeno.substring(0, 1).toUpperCase() + jmeno.substring(1);
        } else {
            this.jmeno = jmeno;
        }
    }
    public void doplnEnergii(int mnozstvi) {
        if (mnozstvi > 0) {
            this.zasobaEnergie += mnozstvi;
        }
    }
    public void nakrmKure(Kure kure, int porce) {
        if (this.zasobaEnergie >= porce) {
            this.zasobaEnergie -= porce;
            kure.najezSe(porce);
            System.out.println(this.jmeno + " nakrmila kure " + kure.getJmeno());
        } else {
            System.out.println("Slepice nema dost energie na krmeni");
        }
    }
}
