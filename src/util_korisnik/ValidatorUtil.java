package util_korisnik;

import karta.Karta;
import util_dogadjaj.DateUtil;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ValidatorUtil {

    private static final String VALIDNE_KARTE = "src/data/validneKarte.csv";
    private static final String ISKORISCENE_KARTE = "src/data/iskoriscenaKarta.csv";
    private static final String CLAN_FILE = "src/data/clan.csv";
    private static final String KUPLJENE_KARTE_FILE = "src/data/kupljeneKarte.csv";
    private static final String DOGADJAJ_FILE = "src/data/dogadjaj.csv";


    public static void validacija() {
        validacijaKarte();
    }

    public static void aktivacija(){
        aktivacijaKarte();
    }

    public static void pretragaAktivnihDogadjaja() { pretraga(); };

    public static void prikazAktiviranihKarata() { aktivneKarte(); };

    private static void validacijaKarte(){

        File fileKupljeneKarte = new File(KUPLJENE_KARTE_FILE);
        Scanner scn = new Scanner(System.in);

        String brojTelefonaID = "";

        if(!fileKupljeneKarte.exists()){
            System.out.println("Fajl ne postoji -> kupljeneKarte.csv");
            return;
        }


        try(BufferedReader brKupljene = new BufferedReader(new FileReader(fileKupljeneKarte))){
            String linijaKupljene;

            while ((linijaKupljene = brKupljene.readLine()) != null){

                String[] podaciKupljene = linijaKupljene.split(",");

                if(podaciKupljene.length < 7){
//                    System.out.println("Preskacem los red u fajlu: " + linijaKupljene);
                    continue;
                }

                int id = Integer.parseInt(podaciKupljene[0].trim());
                brojTelefonaID = podaciKupljene[1].trim();
                String vrstaKarte = podaciKupljene[2].trim();
                String nazivDogadjaja = podaciKupljene[3].trim();
                double cena = Double.parseDouble(podaciKupljene[4]);
                boolean iskoriscena = Boolean.parseBoolean(podaciKupljene[5].trim());
                int kolicina = Integer.parseInt(podaciKupljene[6].trim());

                System.out.println(id + ")" + "Broj ID: " + brojTelefonaID + " Vrsta Karte: " + vrstaKarte + ", Naziv Dogadjaja: " + nazivDogadjaja +
                        ", Cena: " + cena + ", Iskoriscena: " + (iskoriscena? "jeste" : "nije") + ", Kolicina: " + kolicina);
            }

            // OVDE PRAVIM LOGIKU ------------->

            System.out.println("Izaberite koju zelite da validirate: ");
            int izbor = scn.nextInt();
            scn.nextLine();

            // LOGIKA ZA VALIDACIJU --->
            logikaZaValidaciju(izbor, brojTelefonaID);

        }catch (IOException e){
            System.out.println("Greska pri otvaranju kupljeneKarte.csv");
        }
    }

    private static void logikaZaValidaciju(int izbor, String brojTelefonaID){

        File fileKupljeneKarte = new File(KUPLJENE_KARTE_FILE);
        File fileValidne = new File(VALIDNE_KARTE);

        if(!fileKupljeneKarte.exists()){
            System.out.println("Fajl kupljeneKarte.csv ne postoji");
            return;
        }

        boolean validna = false;
        String validnaKarta = null;

        try(BufferedReader br = new BufferedReader(new FileReader(fileKupljeneKarte))){
            String linija;

            while ((linija = br.readLine()) != null){

                if(linija.trim().isEmpty()) continue;

                String[] p = linija.split(",");


                int id = Integer.parseInt(p[0].trim());
                String brTel = p[1].trim();
                String vrsta = p[2].trim();
                String dogadjaj = p[3].trim();
                double cena = Double.parseDouble(p[4].trim());
                boolean iskoriscena = Boolean.parseBoolean(p[5].trim());
                int kolicina = Integer.parseInt(p[6].trim());

                if(id == izbor){

                    if(iskoriscena){
                        System.out.println("Karta je vec iskoriscena!");
                        return;
                    }

                    validna = true;
                    validnaKarta =
                            id + ", " + brTel + ", " + vrsta + ", " +
                                    dogadjaj + ", " + cena + ", false, " + kolicina;

                    System.out.println("Validirana karta:");
                    System.out.println("ID: " + id + ", Dogadjaj: " + dogadjaj + ", Vrsta: " + vrsta);
                    break;
                }
            }

        } catch (IOException e){
            System.out.println("Greska pri citanju kupljeneKarte.csv");
            return;
        }

        if(validna){
            try(FileWriter fw = new FileWriter(fileValidne, true)){
                fw.write(validnaKarta + "\n");
                System.out.println("Validacija karte uspesna!");
            }catch (IOException e){
                System.out.println("Greska pri upisu validneKarte.csv");
            }
        } else {
            System.out.println("Karta sa tim ID-jem nije pronadjena.");
        }
    }


    private static void aktivacijaKarte() {

        File fileValidne = new File(VALIDNE_KARTE);
        File fileAktivne = new File(ISKORISCENE_KARTE);
        Scanner scn = new Scanner(System.in);

        if (!fileValidne.exists()) {
            System.out.println("Fajl ne postoji -> validneKarte.csv");
            return;
        }

        List<String> sveValidne = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileValidne))) {
            String linija;
            while ((linija = br.readLine()) != null) {
                if (!linija.trim().isEmpty()) {
                    sveValidne.add(linija);
                }
            }
        } catch (IOException e) {
            System.out.println("Greska pri citanju validneKarte.csv");
            return;
        }

        if (sveValidne.isEmpty()) {
            System.out.println("Nema validnih karata.");
            return;
        }

        System.out.println("Mozete aktivirati sledece karte:");
        for (String k : sveValidne) {
            String[] p = k.split(",");
            System.out.println(
                    "ID: " + p[0].trim() +
                            ", Broj: " + p[1].trim() +
                            ", Vrsta: " + p[2].trim() +
                            ", Dogadjaj: " + p[3].trim()
            );
        }

        System.out.print("Unesite ID karte za aktivaciju: ");
        int izbor = scn.nextInt();
        scn.nextLine();

        boolean aktivirana = false;

        for (String k : sveValidne) {
            String[] p = k.split(",");
            int id = Integer.parseInt(p[0].trim());

            if (id == izbor) {
                String aktivna =
                        p[0].trim() + ", " +
                                p[1].trim() + ", " +
                                p[2].trim() + ", " +
                                p[3].trim() + ", true";

                try (FileWriter fw = new FileWriter(fileAktivne, true)) {
                    fw.write(aktivna + "\n");
                    System.out.println("Karta je uspesno aktivirana!");
                    aktivirana = true;
                } catch (IOException e) {
                    System.out.println("Greska pri upisu aktivne karte.");
                }
                break;
            }
        }

        if (!aktivirana) {
            System.out.println("Karta sa tim ID-jem nije pronadjena.");
        }
    }

    private static void pretraga(){

        LocalDate danas = LocalDate.now();

        File file = new File(DOGADJAJ_FILE);

        boolean validanDatum = false;

        if(!file.exists()){
            System.out.println("Fajl ne postoji -> dogadjaj.csv");
            return;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String linija;

            while ((linija = br.readLine()) != null){

                if(linija.trim().isEmpty()) continue;

                String[] p = linija.split(",");

                String dogadjaj = p[1].trim();
                String mesto = p[5];
                String gde = p[7];

                LocalDate pocetak = DateUtil.parseToLocalDate(p[2].trim());
                LocalDate kraj = DateUtil.parseToLocalDate(p[3].trim());

                if(danas.isBefore(pocetak)){
                    System.out.println("Dogadjaj: " + dogadjaj + ", Mesto: " + mesto + ", Gde se nalazi: " + gde);
                    validanDatum = true;
                } else if (danas.isAfter(pocetak) && danas.isBefore(kraj)) {
                    System.out.println("Dogadjaj: " + dogadjaj + ", Mesto: " + mesto + ", Gde se nalazi: " + gde);
                    validanDatum = true;
                }else{
                    validanDatum = false;
                    break;
                }
            }
        }catch (IOException e){
            System.out.println("Greska pri ocitavanju -> dogadjaj.csv");
        }

    }

    private static void aktivneKarte(){

        File file = new File(ISKORISCENE_KARTE);

        if(!file.exists()){
            System.out.println("Fajl ne postoji -> iskorisceneKarte.csv");
            return;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String linija;

            while((linija = br.readLine()) != null){

                if(linija.trim().isEmpty()) continue;

                String[] p = linija.split(",");
                int id = Integer.parseInt(p[0].trim());
                String brTel = p[1].trim();
                String vrsta = p[2].trim();
                String dogadjaj = p[3].trim();
                boolean aktivna = Boolean.parseBoolean(p[4].trim());

                System.out.println("Aktivne Karte: ");
                System.out.println("ID: " + id + ", Broj Telefona: " + brTel + ", Vrsta Karte: " + vrsta +
                        ", Dogadjaj: " + dogadjaj + ", Aktivna: " + aktivna);

            }
        }catch (IOException e){
            System.out.println("Greska pri otvaranju iskorisceneKarte.csv");
        }
    }

}

