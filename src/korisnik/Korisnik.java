package korisnik;

public abstract class Korisnik {

    private String ime;
    private String lozinka;

    public Korisnik() {
    }

    public Korisnik(String ime, String lozinka) {
        this.ime = ime;
        this.lozinka = lozinka;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    @Override
    public String toString() {
        return "Korisnik : {\n" +
                "ime='" + ime + "\n" +
                ", lozinka='" + lozinka + "\n" +
                '}';
    }
}
