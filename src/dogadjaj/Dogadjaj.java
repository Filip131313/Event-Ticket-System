package dogadjaj;

import util_korisnik.CsvSerijalizacija;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Dogadjaj implements CsvSerijalizacija {

    private int id;
    private String nazivDogadjaj;
    private LocalDate datumPocetka;
    private LocalDate datumKraja;
    private List<String> sadrzaj = new ArrayList<>();
    private Mesto mesto;

    public Dogadjaj() {
    }

    public Dogadjaj(int id, String nazivDogadjaj, LocalDate datumPocetka,
                    LocalDate datumKraja, List<String> sadrzaj, Mesto mesto) {
        this.id = id;
        this.nazivDogadjaj = nazivDogadjaj;
        this.datumPocetka = datumPocetka;
        this.datumKraja = datumKraja;
        this.sadrzaj = sadrzaj;
        this.mesto = mesto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNazivDogadjaj() {
        return nazivDogadjaj;
    }

    public void setNazivDogadjaj(String nazivDogadjaj) {
        this.nazivDogadjaj = nazivDogadjaj;
    }

    public LocalDate getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(LocalDate datumPocetka) {
        this.datumPocetka = datumPocetka;
    }

    public LocalDate getDatumKraja() {
        return datumKraja;
    }

    public void setDatumKraja(LocalDate datumKraja) {
        this.datumKraja = datumKraja;
    }

    public List<String> getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(List<String> sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String toString() {
        return "Dogadjaj : \n" +
                "Id=" + id + "\n" +
                "Naziv Dogadjaj='" + nazivDogadjaj + "\n" +
                "Datum Pocetka=" + datumPocetka + "\n" +
                "Datum Kraja=" + datumKraja + "\n" +
                "Sadrzaj=" + sadrzaj + "\n" +
                "Mesto=" + mesto + "\n";
    }

    @Override
    public String toCsv() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return id + "," +
                nazivDogadjaj + "," +
                datumPocetka.format(f) + "," +
                datumKraja.format(f) + "," +
                String.join("|", sadrzaj) + "," +
                mesto.toCsv();
    }

    @Override
    public Object fromCsv(String linija) {
        return null;
    }
}
