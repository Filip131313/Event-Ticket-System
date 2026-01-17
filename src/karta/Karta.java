package karta;

import dogadjaj.VrstaKarte;
import util_dogadjaj.DateUtil;
import util_korisnik.CsvSerijalizacija;

import java.io.*;
import java.time.LocalDate;

public class Karta implements Validirajuce, CsvSerijalizacija {

    private static final String DOGADJAJ_FILE = "src/data/dogadjaj.csv";
    private static final String CLAN_FILE = "src/data/clan.csv";

    private static int LAST_ID = ucitajPoslednjiId();
    private int id;
    private String clanKupacBrojTelefonaID;
    private double cenaKarte;
    private String vrstaKarte;
    private String dogadjajZaKojiVaziKarta;
    private boolean iskoriscena;

    public Karta() {
    }

    public Karta(String clanKupacBrojTelefonaID, String vrstaKarte, double cenaKarte, String dogadjajZaKojiVaziKarta,
                 boolean iskoriscena) {
        this.id = LAST_ID++;
        this.clanKupacBrojTelefonaID = clanKupacBrojTelefonaID;
        this.cenaKarte = cenaKarte;
        this.vrstaKarte = vrstaKarte;
        this.dogadjajZaKojiVaziKarta = dogadjajZaKojiVaziKarta;
        this.iskoriscena = iskoriscena;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // LOGIKA ZA POSLEDNJI ID --------->>
    private static int ucitajPoslednjiId() {
        File file = new File("src/data/kupljeneKarte.csv");
        int maxId = 0;

        if (!file.exists()) return 1;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linija;

            while ((linija = br.readLine()) != null) {

                if (linija.trim().isEmpty()) continue;

                String[] podaci = linija.split(",");
                if (podaci.length > 0) {
                    int id = Integer.parseInt(podaci[0].trim());
                    if (id > maxId) {
                        maxId = id;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Greska pri citanju ID-jeva.");
        }

        return maxId + 1;
    }


    public String getClanKupacBrojTelefonaID() {
        return clanKupacBrojTelefonaID;
    }

    public void setClanKupacBrojTelefonaID(String clanKupacBrojTelefonaID) {
        this.clanKupacBrojTelefonaID = clanKupacBrojTelefonaID;
    }

    public double getCenaKarte() {
        return cenaKarte;
    }

    public void setCenaKarte(double cenaKarte) {
        this.cenaKarte = cenaKarte;
    }

    public String getVrstaKarte() {
        return vrstaKarte;
    }

    public void setVrstaKarte(String vrstaKarte) {
        this.vrstaKarte = vrstaKarte;
    }

    public String getDogadjajZaKojiVaziKarta() {
        return dogadjajZaKojiVaziKarta;
    }

    public void setDogadjajZaKojiVaziKarta(String dogadjajZaKojiVaziKarta) {
        this.dogadjajZaKojiVaziKarta = dogadjajZaKojiVaziKarta;
    }

    public boolean isIskoriscena() {
        return iskoriscena;
    }

    public void setIskoriscena(boolean iskoriscena) {
        this.iskoriscena = iskoriscena;
    }

    @Override
    public String toString() {
        return "Karta: " + "\n" +
                "ID: " + clanKupacBrojTelefonaID + "\n" +
                "Cena Karte: " + cenaKarte + "\n" +
                "Vrsta Karte: " + vrstaKarte + "\n" +
                "Dogadjaj Za Koji Vazi Karta: " + dogadjajZaKojiVaziKarta + "\n" +
                "Iskoriscena: " + (iskoriscena ? "Jeste" : "Nije");
    }

    @Override
    public boolean validiraj(String brojTelefona, LocalDate danasnjiDatum) {

        File fileBr = new File(CLAN_FILE);
        File fileDogadjaj = new File(DOGADJAJ_FILE);

        if(!fileBr.exists() || !fileDogadjaj.exists()){
            System.out.println("Fajlovi ne postoje.");
            return false;
        }

        try (BufferedReader brClan = new BufferedReader(new FileReader(fileBr))) {
            String linijaClan;

            while ((linijaClan = brClan.readLine()) != null) {
                String[] podaciClan = linijaClan.split(",");
                if (podaciClan.length < 3) continue;
                String brTelefona = podaciClan[2].trim();

                if (!brTelefona.equals(brojTelefona.trim())) continue;

                // ucitaj sve dogadjaje
                try (BufferedReader brDog = new BufferedReader(new FileReader(fileDogadjaj))) {
                    String linijaDog;

                    while ((linijaDog = brDog.readLine()) != null) {
                        String[] podaciDog = linijaDog.split(",");
                        if (podaciDog.length < 4) continue;

                        LocalDate datumPocetka = DateUtil.parseToLocalDate(podaciDog[2].trim());
                        LocalDate datumKraja = DateUtil.parseToLocalDate(podaciDog[3].trim());

                        // ukljuci datumPocetka i datumKraja
                        if (!danasnjiDatum.isBefore(datumPocetka) && !danasnjiDatum.isAfter(datumKraja)) {
                            return true;
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Greska pri otvaranju fajlova.");
        }

        return false;
    }

    @Override
    public boolean aktiviraj(String brojTelefonaID) {
        LocalDate danas = LocalDate.now();
        if(validiraj(brojTelefonaID, danas)) return true;
        return false;
    }

    @Override
    public String toCsv() {
        return getId() + ", " + getClanKupacBrojTelefonaID() + ", " + getVrstaKarte() + ", " + getDogadjajZaKojiVaziKarta()  + ", " +
               getCenaKarte() + ", " + isIskoriscena();
    }

    @Override
    public Object fromCsv(String linija) {
        return null;
    }
}
