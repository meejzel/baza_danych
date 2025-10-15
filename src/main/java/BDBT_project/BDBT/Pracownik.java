package BDBT_project.BDBT;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Pracownik {
    private int nrPracownika;
    private String imie;
    private String nazwisko;
    @DateTimeFormat(pattern = "dd.MM.yyyy")
    private Date dataUrodzenia;
    private String pesel;
    private  String uwagi;

    public Pracownik(int nrPracownika, String imie, String nazwisko, Date dataUrodzenia, String pesel, String uwagi) {
        this.nrPracownika = nrPracownika;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.dataUrodzenia = dataUrodzenia;
        this.pesel = pesel;
        this.uwagi = uwagi;
    }

    public Pracownik() {

    }

    @Override
    public String toString() {
        return "Pracownik{" +
                "nrPracownika=" + nrPracownika +
                ", imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", dataUrodzenia=" + dataUrodzenia +
                ", pesel='" + pesel + '\'' +
                ", uwagi='" + uwagi + '\'' +
                '}';
    }

    public int getNrPracownika() {
        return nrPracownika;
    }

    public void setNrPracownika(int nrPracownika) {
        this.nrPracownika = nrPracownika;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public Date getDataUrodzenia() {
        return dataUrodzenia;
    }

    public void setDataUrodzenia(Date dataUrodzenia) {
        this.dataUrodzenia = dataUrodzenia;
    }

    public String getPesel() {
        return pesel;
    }

    public void setPesel(String pesel) {
        this.pesel = pesel;
    }

    public String getUwagi() {
        return uwagi;
    }

    public void setUwagi(String uwagi) {
        this.uwagi = uwagi;
    }
}
