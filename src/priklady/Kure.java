package priklady;

public class Kure {
    private String jmeno;
    private int energie;

    public Kure(String jmeno) {
        this.jmeno = jmeno;
    }

    public String getJmeno() {
        return this.jmeno;
    }

    public void najezSe(int jidlo) {
        if (this.energie >= 100) {
            System.out.println("Uz nemuzu");
            return;
        }

        this.energie += jidlo;

        if (this.energie > 100) {
            this.energie = 100;
            System.out.println("Jsem plne, uz nemuzu");
        }
    }
}