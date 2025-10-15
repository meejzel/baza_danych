package BDBT_project.BDBT;

public class Adres {
    private int nrAdresu;
    private String miasto;
    private  String ulica;
    private int nrBudynku;
    private int nrLokalu;
    private int nrPoczty;

    public Adres(){

    }

    public int getNrAdresu() {
        return nrAdresu;
    }

    public void setNrAdresu(int nrAdresu) {
        this.nrAdresu = nrAdresu;
    }

    public String getMiasto() {
        return miasto;
    }

    public void setMiasto(String miasto) {
        this.miasto = miasto;
    }

    public String getUlica() {
        return ulica;
    }

    public void setUlica(String ulica) {
        this.ulica = ulica;
    }

    public int getNrBudynku() {
        return nrBudynku;
    }

    public void setNrBudynku(int nrBudynku) {
        this.nrBudynku = nrBudynku;
    }

    public int getNrLokalu() {
        return nrLokalu;
    }

    public void setNrLokalu(int nrLokalu) {
        this.nrLokalu = nrLokalu;
    }

    public int getNrPoczty() {
        return nrPoczty;
    }

    public void setNrPoczty(int nrPoczty) {
        this.nrPoczty = nrPoczty;
    }

    public Adres(int nrAdresu, String miasto, String ulica, int nrBudynku, int nrLokalu, int nrPoczty) {
        this.nrAdresu = nrAdresu;
        this.miasto = miasto;
        this.ulica = ulica;
        this.nrBudynku = nrBudynku;
        this.nrLokalu = nrLokalu;
        this.nrPoczty = nrPoczty;
    }

    @Override
    public String toString() {
        return "Adres{" +
                "nrAdresu=" + nrAdresu +
                ", miasto='" + miasto + '\'' +
                ", ulica='" + ulica + '\'' +
                ", nrBudynku=" + nrBudynku +
                ", nrLokalu=" + nrLokalu +
                ", nrPoczty=" + nrPoczty +
                '}';
    }
}
