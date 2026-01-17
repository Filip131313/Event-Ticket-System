package ui_korisnik;

import util_korisnik.KojiKorisnik;

import java.util.Scanner;

public class MainUI {

    public void MainUIApp() {

        Scanner scn = new Scanner(System.in);
        boolean isFlag = true;

        String textBlockMain = """
            Izaberi Broj:
            1) Prijava Korisnika
            2) Registracija Korisnika
            3) Izlaz
            """;

        String textBlockUser = """
            Izaberi Korisnika:
            1) Clan
            2) Organizator
            3) Validator
            """;

        while (isFlag) {

            System.out.println(textBlockMain);
            int izbor = Integer.parseInt(scn.nextLine());

            switch (izbor) {

                case 1 -> {
                    System.out.println(textBlockUser);
                    int izborKorisnika = Integer.parseInt(scn.nextLine());

                    switch (izborKorisnika) {
                        case 1 -> KorisnikUI.korisnikPrijava(KojiKorisnik.CLAN);
                        case 2 -> KorisnikUI.korisnikPrijava(KojiKorisnik.ORGANIZATOR);
                        case 3 -> KorisnikUI.korisnikPrijava(KojiKorisnik.VALIDATOR);
                        default -> System.out.println("Pogresan izbor korisnika.");
                    }
                }

                case 2 -> {
                    System.out.println(textBlockUser);
                    int izborKorisnika = Integer.parseInt(scn.nextLine());

                    if (izborKorisnika == 1) {
                        KorisnikUI.korisnikRegistracija(KojiKorisnik.CLAN);
                    } else {
                        System.out.println("Registracija je dozvoljena samo za Clana.");
                    }
                }

                case 3 -> {
                    System.out.println("Dovidjenja!");
                    isFlag = false;
                }

                default -> System.out.println("Pogresan izbor. Izaberite 1, 2 ili 3.");
            }
        }
    }



}
