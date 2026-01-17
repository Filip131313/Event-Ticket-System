package ui_dogadjaj;

import dogadjaj.Mesto;
import util_dogadjaj.DateUtil;
import util_dogadjaj.DogadjajUpisUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DogadjajUI {


    public static void mainKreiranjeDogadjaja() {
        dogadjajApp();
    }
    public static void mainPretragaDogadjaja() { pretragaDogadjajaApp(); };

    private static void dogadjajApp() {

        Scanner scn = new Scanner(System.in);

        System.out.println("Upisite ID dogadjaja: ");
        int idDogadjaja = scn.nextInt();
        scn.nextLine();

        System.out.println("Napravite Dogadjaj");

        System.out.print("Naziv Dogadjaja: ");
        String nazivDogadjaja = scn.nextLine();

        LocalDate datumPocetka = ucitajDatum(scn, "Datum Pocetka (dd/MM/yyyy): ");
        LocalDate datumKraja = ucitajDatum(scn, "Datum Kraja (dd/MM/yyyy): ");

        // LOGICKA PROVERA DATUMA --> Da li je DatumKraja pre DatumaPocetka -->
        if (datumKraja.isBefore(datumPocetka)) {
            System.out.println("Datum kraja ne moze biti pre datuma pocetka!");
            return;
        }


        // Logika za sadrzaj za svaki dan Dogadjaja -->
        List<String> sadrzajZaSvakiDan = new ArrayList<>();
        LocalDate trenutni = datumPocetka;

        while (!trenutni.isAfter(datumKraja)) {
            System.out.println("Sadrzaj za datum " + trenutni + ": ");
            String sadrzaj = scn.nextLine();
            sadrzajZaSvakiDan.add(sadrzaj);

            trenutni = trenutni.plusDays(1);
        }

        // Mesto odrzavanja DOGADJAJA -->

        System.out.println("Naziv Mesta: ");
        String nazivMesta = scn.nextLine();

        System.out.println("Adresa u Mestu: ");
        String adresaUMestu = scn.nextLine();

        System.out.println("Prostorija/Plac u kojoj se Odrzava Dogadjaj: ");
        String prostorija = scn.nextLine();

        Mesto mestoDogadjaja = new Mesto(nazivMesta, adresaUMestu, prostorija);

        // PROVERA CSV I UPIS DOGADJAJA ------------>
        DogadjajUpisUtil.upisIProveraIdDogadjaj(idDogadjaja, nazivDogadjaja, datumPocetka, datumKraja,
                sadrzajZaSvakiDan, mestoDogadjaja);



    }

    private static LocalDate ucitajDatum(Scanner scn, String datum) {
        while (true) {
            System.out.println(datum);
            String unos = scn.nextLine();

            if (DateUtil.isValid(unos)) {
                return DateUtil.parseToLocalDate(unos);
            } else {
                System.out.println("Pogresan format! Primer: 25/12/2026");
            }
        }
    }

    private static void pretragaDogadjajaApp(){
        DogadjajUpisUtil.pretragaDogadjajaUtil();
    }

}
