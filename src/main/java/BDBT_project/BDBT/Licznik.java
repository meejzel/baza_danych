package BDBT_project.BDBT;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Licznik {
    private int nrLicznika;
    @DateTimeFormat(pattern = "dd.MM.yyyy")
    private Date dataKontroli;
    @DateTimeFormat(pattern = "dd.MM.yyyy")
    private Date dataZalozenia;
    @DateTimeFormat(pattern = "dd.MM.yyyy")
    private Date terminSerwisu;
    private int stan;
    private int nrUmowy;

    public int getNrLicznika() {
        return nrLicznika;
    }

    public void setNrLicznika(int nrLicznika) {
        this.nrLicznika = nrLicznika;
    }

    public Date getDataKontroli() {
        return dataKontroli;
    }

    public void setDataKontroli(Date dataKontroli) {
        this.dataKontroli = dataKontroli;
    }

    public Date getDataZalozenia() {
        return dataZalozenia;
    }

    public void setDataZalozenia(Date dataZalozenia) {
        this.dataZalozenia = dataZalozenia;
    }

    public Date getTerminSerwisu() {
        return terminSerwisu;
    }

    public void setTerminSerwisu(Date dataSerwisu) {
        this.terminSerwisu = dataSerwisu;
    }

    public int getStan() {
        return stan;
    }

    public void setStan(int stan) {
        this.stan = stan;
    }

    public int getNrUmowy() {
        return nrUmowy;
    }

    public void setNrUmowy(int nrUmowy) {
        this.nrUmowy = nrUmowy;
    }

    @Override
    public String toString() {
        return "Licznik{" +
                "nrLicznika=" + nrLicznika +
                ", dataKontroli='" + dataKontroli + '\'' +
                ", dataZalozenia='" + dataZalozenia + '\'' +
                ", dataSerwisu='" + terminSerwisu + '\'' +
                ", stan=" + stan +
                ", nrUmowyL=" + nrUmowy +
                '}';
    }

    public Licznik() {

    }

    public Licznik(int nrLicznika, Date dataKontroli, Date dataZalozenia, Date terminSerwisu, int stan, int nrUmowy) {
        this.nrLicznika = nrLicznika;
        this.dataKontroli = dataKontroli;
        this.dataZalozenia = dataZalozenia;
        this.terminSerwisu = terminSerwisu;
        this.stan = stan;
        this.nrUmowy = nrUmowy;
    }

}
