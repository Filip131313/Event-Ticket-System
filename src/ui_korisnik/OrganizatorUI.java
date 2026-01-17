package ui_korisnik;

import ui_dogadjaj.DogadjajUI;
import ui_dogadjaj.MainUIDogadjaj;
import util_korisnik.ValidatorUtil;

import java.util.Scanner;

public class OrganizatorUI {

    public static void mainOrganizator(){
        organizatorApp();
    }


    private static void organizatorApp() {

        Scanner scn = new Scanner(System.in);
        boolean isFlag = true;

        while (isFlag) {
            System.out.println("Dobrodosli na stranicu!");
            System.out.println("1) Kreiranje Dogadjaja");
            System.out.println("2) Pretraga aktivnih dogadjaja");
            System.out.println("3) Prikaz aktiviranih karata");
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

            switch (izbor) {
                case 1 -> MainUIDogadjaj.kreiranjeDogadjaja();
                case 2 -> ValidatorUtil.pretragaAktivnihDogadjaja();
                case 3 -> ValidatorUtil.prikazAktiviranihKarata();
                case 4 -> {
                    System.out.println("Hvala Vam i dovidjenja!");
                    isFlag = false;
                }
                default -> System.out.println("Pogresan izbor!");
            }
        }
    }

}
