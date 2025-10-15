package BDBT_project.BDBT;

public class Klient {
    private int nrKlienta;
    private String email;
    private  String telefon;
    private  String typKlienta;
    private  String haslo;

    public String getHaslo() {
        return haslo;
    }

    public void setHaslo(String haslo) {
        this.haslo = haslo;
    }

    public Klient(){

    }

    public int getNrKlienta() {
        return nrKlienta;
    }

    public void setNrKlienta(int nrKlienta) {
        this.nrKlienta = nrKlienta;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getTypKlienta() {
        return typKlienta;
    }

    public void setTypKlienta(String typKlienta) {
        this.typKlienta = typKlienta;
    }

    @Override
    public String toString() {
        return "Klient{" +
                "nrKlienta=" + nrKlienta +
                ", email='" + email + '\'' +
                ", telefon='" + telefon + '\'' +
                ", typKlienta='" + typKlienta + '\'' +
                ", haslo='" + haslo + '\'' +
                '}';
    }

    public Klient(int nrKlienta, String email, String telefon, String typKlienta, String haslo) {
        this.nrKlienta = nrKlienta;
        this.email = email;
        this.telefon = telefon;
        this.typKlienta = typKlienta;
        this.haslo = haslo;
    }
}
