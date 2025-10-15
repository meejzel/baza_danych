package BDBT_project.BDBT;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Umowa {
    private int nrUmowy;
    @DateTimeFormat(pattern = "dd.MM.yyyy")
    private Date dataZawarcia;
    @DateTimeFormat(pattern = "dd.MM.yyyy")
    private Date dataWygasniecia;
    private int kwota;
    private String rodzajUmowy;
    private int nrKlienta;
    private int nrPracownika;

    public Umowa(int nrUmowy, Date dataZawarcia, Date dataWygasniecia, int kwota, String rodzajUmowy, int nrKlienta, int nrPracownika) {
        this.nrUmowy = nrUmowy;
        this.dataZawarcia = dataZawarcia;
        this.dataWygasniecia = dataWygasniecia;
        this.kwota = kwota;
        this.rodzajUmowy = rodzajUmowy;
        this.nrKlienta = nrKlienta;
        this.nrPracownika = nrPracownika;
    }

    public Umowa() {

    }

    @Override
    public String toString() {
        return "Umowa{" +
                "nrUmowy=" + nrUmowy +
                ", dataZawarcia=" + dataZawarcia +
                ", dataWygasniecia=" + dataWygasniecia +
                ", kwota=" + kwota +
                ", rodzaj='" + rodzajUmowy + '\'' +
                ", nrKlienta=" + nrKlienta +
                ", nrPracownika=" + nrPracownika +
                '}';
    }

    public int getNrUmowy() {
        return nrUmowy;
    }

    public void setNrUmowy(int nrUmowy) {
        this.nrUmowy = nrUmowy;
    }

    public Date getDataZawarcia() {
        return dataZawarcia;
    }

    public void setDataZawarcia(Date dataZawarcia) {
        this.dataZawarcia = dataZawarcia;
    }

    public Date getDataWygasniecia() {
        return dataWygasniecia;
    }

    public void setDataWygasniecia(Date dataWygasniecia) {
        this.dataWygasniecia = dataWygasniecia;
    }

    public int getKwota() {
        return kwota;
    }

    public void setKwota(int kwota) {
        this.kwota = kwota;
    }

    public String getRodzajUmowy() {
        return rodzajUmowy;
    }

    public void setRodzajUmowy(String rodzaj) {
        this.rodzajUmowy = rodzaj;
    }

    public int getNrKlienta() {
        return nrKlienta;
    }

    public void setNrKlienta(int nrKlienta) {
        this.nrKlienta = nrKlienta;
    }

    public int getNrPracownika() {
        return nrPracownika;
    }

    public void setNrPracownika(int nrPracownika) {
        this.nrPracownika = nrPracownika;
    }
}
