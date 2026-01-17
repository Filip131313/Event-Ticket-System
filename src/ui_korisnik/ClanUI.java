package ui_korisnik;

import dogadjaj.VrstaKarte;
import karta.Karta;
import korisnik.Clan;
import util_korisnik.ValidatorUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClanUI {

    private static final String DOGADJAJ_FILE = "src/data/dogadjaj.csv";
    private static final String CLAN_FILE = "src/data/clan.csv";
    private static final String CENA_KARTE_DOGADJAJ = "src/data/dogadjajCenaKarte.csv";
    private static final String KUPLJENE_KARTE = "src/data/kupljeneKarte.csv";

    public static void mainClan(String brojTelefona){
        clanApp(brojTelefona);
    }


    private static void clanApp(String brojTelefona){

        Scanner scn = new Scanner(System.in);
        boolean isFlag = true;

        while (isFlag) {
            System.out.println("Dobrodosli na stranicu!");
            System.out.println("1) Kupovina Karata");
            System.out.println("2) Pretraga aktivnih dogadjaja");
            System.out.println("3) Prikaz kupljenih karata");
            System.out.println("4) Odjava");

            int izbor;
            try {
                izbor = scn.nextInt();
                scn.nextLine();
            } catch (Exception e) {
                System.out.println("Unesite broj od 1 do 4!");
                scn.nextLine();
                continue;
            }

            switch (izbor){
                case 1 -> kupovinaKarata(brojTelefona);
                case 2 -> ValidatorUtil.pretragaAktivnihDogadjaja();
                case 3 -> prikazKupljenihKarata(brojTelefona);
                case 4 -> {
                    System.out.println("Hvala Vam i dovidjenja");
                    isFlag = false;
                }
                default -> System.out.println("Pogresan izbor!");

            }
        }

    }

    private static void kupovinaKarata(String brojTelefonaID){

        Scanner scn = new Scanner(System.in);

        File file = new File(DOGADJAJ_FILE);
        if(file.exists()){
            try(BufferedReader br = new BufferedReader(new FileReader(DOGADJAJ_FILE))){
                String linija;

                while ((linija = br.readLine()) != null) {
                    String[] dogPodaci = linija.split(",");
                    int dogadjajId = Integer.parseInt(dogPodaci[0].trim());
                    String nazivDogadjaja = dogPodaci[1].trim();
                    System.out.println("-----------------");
                    System.out.println("Dogadjaj: " + nazivDogadjaja + " (ID: " + dogadjajId + " )");

                    boolean imaKarata = false;

                    File file1 = new File(CENA_KARTE_DOGADJAJ);
                    if (file1.exists()){
                        try(BufferedReader br1 = new BufferedReader(new FileReader(file1))){
                            String linijaKarta;


                            while((linijaKarta = br1.readLine()) != null){
                                String[] karta = linijaKarta.split(",");
                                int kartaId = Integer.parseInt(karta[0].trim());

                                if (kartaId == dogadjajId) {
                                    imaKarata = true;

                                    String vrsta = karta[1].trim();
                                    int kolicina = Integer.parseInt(karta[2].trim());
                                    double cena = Double.parseDouble(karta[3].trim());


                                    System.out.println(" - " + vrsta +
                                            " | kom: " + kolicina +
                                            " | cena u dolarima: " + cena);
                                }
                            }
                        }catch (IOException e){
                            System.out.println("Greska pri ocitavanju dogadjajCenaKarata.csv.");
                        }

                        if(!imaKarata){
                            System.out.println("Nema karata za ovaj dogadjaj!");
                        }
                    }
                }

            }catch (IOException e){
                System.out.println("Greska pri ocitavanju dogadjaj.csv.");
            }
        }

        System.out.println("\nIzaberite Dogadjaj po njegovom ID: ");
        int izbor = scn.nextInt();
        scn.nextLine();
        izborZaDogadjajIKupovinuKarata(izbor, brojTelefonaID);

    }

    private static void izborZaDogadjajIKupovinuKarata(int izbor, String brojTelefonaID) {

        Scanner scn = new Scanner(System.in);

        File dogFile = new File(DOGADJAJ_FILE);
        File kartaFile = new File(CENA_KARTE_DOGADJAJ);

        boolean dogadjajPronadjen = false;
        String nazivDog = "";

        try (BufferedReader br = new BufferedReader(new FileReader(dogFile))) {
            String linijaDog;

            while ((linijaDog = br.readLine()) != null) {

                String[] dogPodaci = linijaDog.split(",");
                int dogadjajId = Integer.parseInt(dogPodaci[0].trim());
                String nazivDogadjaja = dogPodaci[1].trim();

                if (dogadjajId == izbor) {
                    dogadjajPronadjen = true;

                    System.out.println("-----------------");
                    System.out.println("Dogadjaj: " + nazivDogadjaja + " (ID: " + dogadjajId + ")");
                    System.out.println("Karte:");
                    nazivDog = nazivDogadjaja;

                    // UCITAVANJE KARATA
                    try (BufferedReader br1 = new BufferedReader(new FileReader(kartaFile))) {
                        String linijaKarte;
                        boolean imaKarata = false;

                        while ((linijaKarte = br1.readLine()) != null) {
                            String[] karta = linijaKarte.split(",");

                            int kartaId = Integer.parseInt(karta[0].trim());

                            if (kartaId == dogadjajId) {
                                imaKarata = true;

                                String vrsta = karta[1].trim();
                                int kolicina = Integer.parseInt(karta[2].trim());
                                double cena = Double.parseDouble(karta[3].trim());

                                System.out.println(" - " + vrsta +
                                        " | kom: " + kolicina +
                                        " | cena: " + cena);
                            }
                        }

                        if (!imaKarata) {
                            System.out.println("Nema karata za ovaj dogadjaj.");
                        }
                    }
                    break; // izlazimo jer smo nasli dogadjaj
                }
            }

            if (!dogadjajPronadjen) {
                System.out.println("Dogadjaj sa tim ID-jem ne postoji.");
            }

        } catch (IOException e) {
            System.out.println("Greska pri citanju fajlova.");
        }

        System.out.println("\nIzaberite vrstu karte (PORODICNA / GRUPNA / INDIVIDUALNA): ");
        String izborZaVrstu = scn.nextLine();
        izborZaVrstuKarte(izborZaVrstu, izbor, brojTelefonaID, nazivDog);
    }

    private static void izborZaVrstuKarte(String izbor, int id, String brojTelefonaID, String nazivDogadjaj){
        Scanner scn = new Scanner(System.in);

        switch (izbor.toUpperCase()){
            case "PORODICNA" -> izabraneKarte("PORODICNA",id, brojTelefonaID, nazivDogadjaj);
            case "GRUPNA" -> izabraneKarte("GRUPNA",id, brojTelefonaID, nazivDogadjaj);
            case "INDIVIDUALNA" -> izabraneKarte("INDIVIDUALNA",id, brojTelefonaID, nazivDogadjaj);
            case "IZLAZ" -> {
                System.out.println("Hvala Vam i dovidjenja!");
            }
            default -> System.out.println("Pogresan izbor -> Porodicna, Grupna ili Individualna: ");
        }
    }

    // METODA ZA IZABRANE KARTE -------->

    private static void izabraneKarte(String vrstakarte, int dogadjajId, String brojTelefonaID, String nazivDogadjaja){
        Scanner scn = new Scanner(System.in);
        System.out.println("Izabrali ste Porodicnu Kartu");

        File fileClan = new File(CLAN_FILE);
        File file = new File(CENA_KARTE_DOGADJAJ);

        if (!file.exists()){
            System.out.println("Fajl sa kartama ne postoji!!");
            return;
        }

        List<String> noviRedoviZaDogadjajKarte = new ArrayList<>();
        List<String> kupljeneKarteZaClana = new ArrayList<>();
        boolean kartaPronadjena = false;

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String linijaKarte;

            while ((linijaKarte = br.readLine()) != null) {
                String[] podaci = linijaKarte.split(",");
                int id = Integer.parseInt(podaci[0].trim());
                String vrsta = podaci[1].trim();
                int kolicina = Integer.parseInt(podaci[2].trim());
                double cena = Double.parseDouble(podaci[3].trim());

                if(id == dogadjajId && vrsta.equalsIgnoreCase(vrstakarte.toUpperCase())) {
                    kartaPronadjena = true;

                    System.out.println("Trenutno dostupno " + vrstakarte.toLowerCase() + " karata: " + kolicina);
                    System.out.println("Cena u $ jedne karte je: " + cena);
                    System.out.println("Koliko karata zelite da kupite: ");
                    int kupovina = scn.nextInt();
                    scn.nextLine();

                    double sumaNovcaZaKarte = cena * kupovina;


                    if(proveraStanja(brojTelefonaID,sumaNovcaZaKarte)){
                        if(kupovina > kolicina){
                            System.out.println("Nema dovoljno karata! Kupovina nije moguca.");
                        }else {
                            kolicina -= kupovina;
                            System.out.println("Kupovina uspesna! Preostalo karata: " + kolicina);

                            File fileNovaKarta = new File(KUPLJENE_KARTE);

                            Karta novaKarta = new Karta(
                                    brojTelefonaID,
                                    vrstakarte,
                                    cena,
                                    nazivDogadjaja,
                                    false
                            );
                            try(FileWriter fileWriterKupljeneKarte = new FileWriter(fileNovaKarta, true)){
                                fileWriterKupljeneKarte.write(novaKarta.toCsv() + ", " + kupovina + "\n");
                                System.out.println("Nova karta je upisana u fajl kupljeneKarte.csv");
                            }catch (IOException e){
                                System.out.println("Greska pri ocitavanju kupljeneKarte.csv");
                            }

                            kupljeneKarteZaClana.add(nazivDogadjaja);
                            ubacivanjeKarataUClan(brojTelefonaID, kupljeneKarteZaClana);
                        }

                        noviRedoviZaDogadjajKarte.add(id + ", " + vrsta + ", " + kolicina + ", " + cena);
                    }
                }else{
                    noviRedoviZaDogadjajKarte.add(linijaKarte);
                }
            }

        }catch (IOException e){
            System.out.println("Greska pri ocitavanju dogadjajCenaKarata.csv");
        }

        if(!kartaPronadjena){
            System.out.println("Nema " + vrstakarte.toLowerCase() + " karata za ovaj dogadjaj.");
            return;
        }

        // Ponovo upisujemo CSV fajl sa novim kolicinama
        try (FileWriter fw = new FileWriter(file, false)) {
            for (String r : noviRedoviZaDogadjajKarte) {
                fw.write(r + "\n");
            }
        } catch (IOException e) {
            System.out.println("Greska pri upisu fajla dogadjajCenaKarate.csv");
        }
    }


    private static boolean proveraStanja(String brojTelefonaID, double sumaZaKarte) {

        Scanner scn = new Scanner(System.in);
        File file = new File(CLAN_FILE);

        if (!file.exists()) {
            System.out.println("Fajl ne postoji -> clan.csv");
            return false;
        }

        List<String> sviRedovi = new ArrayList<>();
        boolean pronadjen = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linija;

            while ((linija = br.readLine()) != null) {

                String[] podaci = linija.split(",");

                if (podaci.length < 4) {
                    sviRedovi.add(linija);
                    continue;
                }

                String brTel = podaci[2].trim();

                if (brTel.equals(brojTelefonaID.trim())) {
                    pronadjen = true;

                    double stanje = Double.parseDouble(podaci[3].trim());

                    if (stanje < sumaZaKarte) {
                        System.out.println("Nemate dovoljno sredstava.");
                        System.out.println("1) Dopuni racun");
                        System.out.println("2) Odustani");

                        int izbor = scn.nextInt();
                        scn.nextLine();

                        if (izbor == 1) {
                            stanje = dopuniRacun(stanje);
                        } else {
                            System.out.println("Kupovina otkazana.");
                            return false;
                        }
                    }

                    stanje -= sumaZaKarte;
                    podaci[3] = String.valueOf(stanje);
                    linija = String.join(",", podaci);
                }

                sviRedovi.add(linija);
            }

        } catch (IOException e) {
            System.out.println("Greska pri citanju clan.csv");
            return false;
        }

        if (!pronadjen) {
            System.out.println("Clan nije pronadjen.");
            return false;
        }

        try (FileWriter fw = new FileWriter(file, false)) {
            for (String r : sviRedovi) {
                fw.write(r + "\n");
            }
        } catch (IOException e) {
            System.out.println("Greska pri upisu clan.csv");
        }

        return true;
    }



    private static void ubacivanjeKarataUClan(String brojTelefonaID, List<String> noveKarte) {

        File file = new File(CLAN_FILE);
        if (!file.exists()) {
            System.out.println("Fajl ne postoji -> clan.csv");
            return;
        }

        List<String> sviRedovi = new ArrayList<>();
        boolean pronadjen = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linija;

            while ((linija = br.readLine()) != null) {

                String[] podaci = linija.split(",");

                if(podaci.length < 4) continue;

                String ime = podaci[0].trim();
                String lozinka = podaci[1].trim();
                String brTel = podaci[2].trim();
                double novac = Double.parseDouble(podaci[3].trim());

                // ucitavamo stare karte
                List<String> stareKarte = new ArrayList<>();
                if (podaci.length >= 5 && !podaci[4].trim().isEmpty()) {
                    stareKarte.addAll(List.of(podaci[4].split(";")));
                }

                if (brTel.equals(brojTelefonaID)) {
                    pronadjen = true;
                    stareKarte.addAll(noveKarte); // DODAJEMO NOVE KARTE
                }

                Clan clan = new Clan(ime, lozinka, brTel, novac, stareKarte);
                sviRedovi.add(clan.toCsv());
            }

        } catch (IOException e) {
            System.out.println("Greska pri citanju clan.csv");
            return;
        }

        if (!pronadjen) {
            System.out.println("Clan nije pronadjen.");
            return;
        }

        // PREPISIVANJE FAJLA
        try (FileWriter fw = new FileWriter(file, false)) {
            for (String r : sviRedovi) {
                fw.write(r + "\n");
            }
        } catch (IOException e) {
            System.out.println("Greska pri upisu clan.csv");
        }

        System.out.println("Karte uspesno dodate clanu!");
    }

    private static double dopuniRacun(double trenutnoStanje) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Unesite iznos za dopunu: ");
        double dodatak = scn.nextDouble();
        scn.nextLine();

        return trenutnoStanje + dodatak;
    }


    // PRIKAZ KUPLJENIH KARATA ------------->>

    private static void prikazKupljenihKarata(String brojTelefonaID){

        File file = new File(CLAN_FILE);
        if(!file.exists()){
            System.out.println("Fajl ne postoji -> clan.csv");
            return;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String linija;

            while ((linija = br.readLine()) != null) {
                String[] podaci = linija.split(",");
                String brtel = podaci[2].trim();

                if(brtel.equals(brojTelefonaID)){
                    String[] kupljeneKarte = podaci[4].split(";");
                    System.out.println("Ovo su karte koje ste vi kupili: ");
                    for (String karta : kupljeneKarte) {
                        System.out.println("- " + karta.trim());
                    }
                }else{
                    System.out.println("Broj ne postoji!");
                }
            }
        }catch (IOException e){
            System.out.println("Greska pri ocitavanju clan.csv");
        }
    }


}
