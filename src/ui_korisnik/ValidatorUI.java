package ui_korisnik;

import util_korisnik.ValidatorUtil;

import java.util.Scanner;

public class ValidatorUI {

    public static void mainValidator(){
        validatorApp();
    }


    private static void validatorApp(){

        Scanner scn = new Scanner(System.in);

        String textBlock = """
                        Dobrodosli na stranicu!
                        1) Validacija Karte"
                        2) Aktiviranje Karte
                        3) Pretraga Aktivnih Dogadjaja
                        4) Prikaz Aktiviranih Karata
                        5) Odjava
                """;

        boolean isFlag = true;

        while(isFlag){
            System.out.println(textBlock);
            int izbor = scn.nextInt();

            switch (izbor){
                case 1 -> ValidatorUtil.validacija();
                case 2 -> ValidatorUtil.aktivacija();
                case 3 -> ValidatorUtil.pretragaAktivnihDogadjaja();
                case 4 -> ValidatorUtil.prikazAktiviranihKarata();
                case 5 -> {
                    System.out.println("Dovidjenja");
                    isFlag = false;
                }
                default -> System.out.println("Pogresan izbor: 1,2,3,4,5");
            }
        }
    }


}
