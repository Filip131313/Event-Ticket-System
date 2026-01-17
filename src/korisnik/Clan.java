package korisnik;

import util_korisnik.CsvSerijalizacija;

import java.util.ArrayList;
import java.util.List;

public class Clan extends Korisnik implements CsvSerijalizacija {

    private String brojTelefona;
    private double novcanaSredstva;
    List<String> kupljeneKarte = new ArrayList<>();

    public Clan() {
    }

    public Clan(String ime, String lozinka, String brojTelefona){
        this(ime, lozinka, brojTelefona, 0.0, null);
    }

    public Clan(String ime, String lozinka, String brojTelefona, double novcanaSredstva, List<String> kupljeneKarte) {
        super(ime, lozinka);
        this.kupljeneKarte =
                (kupljeneKarte == null) ? new ArrayList<>() : kupljeneKarte;
        this.novcanaSredstva = novcanaSredstva;
        this.brojTelefona = brojTelefona;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    public double getNovcanaSredstva() {
        return novcanaSredstva;
    }

    public void setNovcanaSredstva(double novcanaSredstva) {
        this.novcanaSredstva = novcanaSredstva;
    }

    public List<String> getKupljeneKarte() {
        return kupljeneKarte;
    }

    public void setKupljeneKarte(List<String> kupljeneKarte) {
        this.kupljeneKarte = kupljeneKarte;
    }

    @Override
    public String toCsv() {
        String karte = String.join(";", kupljeneKarte);
        return getIme() + ", " + getLozinka() + ", " + getBrojTelefona() + ", " + getNovcanaSredstva() + ", " + karte;
    }

    @Override
    public Clan fromCsv(String linija) {
        String[] p = linija.split(",");
        return new Clan(p[0], p[1], p[2]);
    }


    @Override
    public String toString() {
        return "Clan : \n" +
                "Broj Telefona='" + brojTelefona + "\n" +
                "Novcana Sredstva=" + novcanaSredstva + "\n" +
                "Kupljene Karte=" + kupljeneKarte + "\n";
    }


}


