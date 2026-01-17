package dogadjaj;

import util_korisnik.CsvSerijalizacija;

public class Mesto implements CsvSerijalizacija {

    private String nazivMesta;
    private String adresa;
    private String prostorija;

    public Mesto() {
    }

    public Mesto(String nazivMesta, String adresa, String prostorija) {
        this.nazivMesta = nazivMesta;
        this.adresa = adresa;
        this.prostorija = prostorija;
    }

    public String getNazivMesta() {
        return nazivMesta;
    }

    public void setNazivMesta(String nazivMesta) {
        this.nazivMesta = nazivMesta;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getProstorija() {
        return prostorija;
    }

    public void setProstorija(String prostorija) {
        this.prostorija = prostorija;
    }

    @Override
    public String toString() {
        return "Mesto: \n" +
                "Naziv Mesta='" + nazivMesta + "\n" +
                "Adresa='" + adresa + "\n" +
                "Prostorija='" + prostorija + "\n";
    }

    @Override
    public String toCsv() {
        return getNazivMesta() + ", " + getAdresa() + ", " + getProstorija();
    }

    @Override
    public Object fromCsv(String linija) {
        return null;
    }
}
