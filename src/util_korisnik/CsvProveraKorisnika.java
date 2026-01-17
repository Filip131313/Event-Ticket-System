package util_korisnik;

import korisnik.Clan;
import ui_korisnik.ClanUI;
import ui_korisnik.OrganizatorUI;
import ui_korisnik.ValidatorUI;

import java.io.*;
import java.util.Scanner;

public class CsvProveraKorisnika {


    private static final String CLAN_FILE = "src/data/clan.csv";
    private static final String ORGANIZATOR_FILE = "src/data/organizator.csv";
    private static final String VALIDATOR_FILE = "src/data/validatori.csv";

    private KojiKorisnik proveraKorisnika;


    public static void mainMethodRegistracija(KojiKorisnik korisnik) {

        switch (korisnik){
            case CLAN -> proveraIUpisClana();
            case ORGANIZATOR -> organizatorRegistracija();
            case VALIDATOR -> validatorRegistracija();
        }
    }

    public static void mainMethodProvera(KojiKorisnik korisnik) {

        switch (korisnik){
            case CLAN -> proveraClana();
            case ORGANIZATOR -> proveraOrganizatora();
            case VALIDATOR -> proveraValidatora();
        }
    }


    private static void proveraIUpisClana(){

        int counter = 0;

        System.out.println("Izabrali ste Registraciju Clana.");
        Scanner scn = new Scanner(System.in);

        System.out.println("Unesite ime: ");
        String ime = scn.nextLine();

        System.out.println("Unesite Lozinku: ");
        String lozinka = scn.nextLine();

        System.out.println("Unesite Broj Telefona: ");
        String brojTelefona = scn.nextLine();

        boolean postojiBroj = false;

        File file = new File(CLAN_FILE);

        // PROVERA
        if(file.exists()){
            try (BufferedReader br = new BufferedReader(new FileReader(CLAN_FILE))) {
                String linija;

                while ((linija = br.readLine()) != null) {
                    String[] podaci = linija.split(",");

                    if(podaci.length < 3) continue;

                    if (podaci[2].trim().equalsIgnoreCase(brojTelefona.trim())) {
                        postojiBroj = true;
                        break;
                    }
                }
            } catch (IOException e) {
                System.out.println("Greska pri ocitavanju.");
                return;
            } catch (NumberFormatException e){
                System.out.println("Postoji Broj, probaj opet");
                return;
            }


            // UPIS
            if (postojiBroj) {
                System.out.println("Postoji clan sa tim brojem telefona!");
            } else {
                Clan clan = new Clan(ime, lozinka, brojTelefona);

                try (FileWriter fw = new FileWriter(CLAN_FILE, true)) {
                    fw.write(clan.toCsv() + "\n");
                    System.out.println("Clan uspesno upisan u fajl!");
                } catch (IOException e) {
                    System.out.println("Greska pri registraciji.");
                }
            }
            counter++;
        }

    }

    private static void organizatorRegistracija(){
        System.out.println("Organizator je unet direktno u fajl prilikom zaposlenja.");
    }

    private static void validatorRegistracija(){
        System.out.println("Validator je unet direktno u fajl prilikom zaposlenja.");
    }

    private static void proveraClana() {

        Scanner scn = new Scanner(System.in);
        File file = new File(CLAN_FILE);

        int pokusaji = 0;
        final int MAX_POKUSAJA = 3;

        while (pokusaji < MAX_POKUSAJA) {

            System.out.print("Ime: ");
            String ime = scn.nextLine();

            System.out.print("Lozinka: ");
            String lozinka = scn.nextLine();

            boolean uspesnaPrijava = false;
            String brojTelefona = "";

            if (file.exists()) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String linija;

                    while ((linija = br.readLine()) != null) {
                        String[] podaci = linija.split(",");


                        if (podaci[0].trim().equals(ime.trim())
                                && podaci[1].trim().equals(lozinka.trim())) {
                            brojTelefona = podaci[2].trim();
                            uspesnaPrijava = true;
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Greska pri ocitavanju.");
                    return;
                }
            }

            if (uspesnaPrijava) {
                System.out.println("Uspesna prijava!");
                ClanUI.mainClan(brojTelefona);
                return;
            } else {
                pokusaji++;
                System.out.println("Pogresni podaci. Preostalo pokusaja: "
                        + (MAX_POKUSAJA - pokusaji));
            }
        }

        System.out.println("Previse neuspesnih pokusaja. Prijava blokirana.");
    }


    private static void proveraOrganizatora() {
        Scanner scn = new Scanner(System.in);

        boolean uspesnaPrijava = false;

        System.out.println("Izabrali ste prijavu za opciju Organizator.");
        System.out.print("Ime: ");
        String ime = scn.nextLine();

        System.out.print("Lozinka: ");
        String lozinka = scn.nextLine();

        File file = new File(ORGANIZATOR_FILE);



        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String linija;

                while ((linija = br.readLine()) != null) {
                    String[] podaci = linija.split(",");

                    if (podaci[0].trim().equals(ime.trim())
                            && podaci[1].trim().equals(lozinka.trim())) {

                        uspesnaPrijava = true;
                        break;
                    }
                }
            } catch (IOException e) {
                System.out.println("Greska pri ocitavanju.");
                return;
            }
        }

        if (uspesnaPrijava) {
            OrganizatorUI.mainOrganizator();
        } else {
            System.out.println("Ime ili lozinka nisu dobro uneti.");
        }
    }



    private static void proveraValidatora() {
        Scanner scn = new Scanner(System.in);

        System.out.println("Izabrali ste prijavu za opciju Validatora.");
        System.out.print("Ime: ");
        String ime = scn.nextLine();

        System.out.print("Lozinka: ");
        String lozinka = scn.nextLine();

        File file = new File(VALIDATOR_FILE);

        boolean uspesnaPrijava = false;

        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String linija;

                while ((linija = br.readLine()) != null) {
                    String[] podaci = linija.split(",");

                    if (podaci[0].trim().equals(ime.trim())
                            && podaci[1].trim().equals(lozinka.trim())) {

                        uspesnaPrijava = true;
                        break;
                    }
                }
            } catch (IOException e) {
                System.out.println("Greska pri ocitavanju.");
                return;
            }
        }

        if (uspesnaPrijava) {
            ValidatorUI.mainValidator();
        } else {
            System.out.println("Ime ili lozinka nisu dobro uneti.");
        }
    }



    // ----


}
