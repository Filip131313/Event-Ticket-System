package util_dogadjaj;

import dogadjaj.VrstaKarte;

import java.io.*;
import java.util.Scanner;

public class CenaKarataDogadjajaUtil {

    private static final String DOGADJAJ_CENA_KARTE = "src/data/dogadjajCenaKarte.csv";
    private static final String DOGADJAJ_FILE = "src/data/dogadjaj.csv";

    // Ovde mi treba logika za cenu svih vrsta karata sa Dogadjaja !
    public static void mainCenaKarata(int id){
        cenaKarataApp(id);
    }


    private static void cenaKarataApp(int id) {

        Scanner scn = new Scanner(System.in);
        System.out.println("Koliko ce biti " + VrstaKarte.PORODICNA.toString() + " karata: ");
        int kolikoPorodicnih = scn.nextInt();
        scn.nextLine();

        System.out.println("Cena u $: ");
        double cenaPorodicnih = scn.nextDouble();
        scn.nextLine();

        System.out.println("Koliko ce biti " + VrstaKarte.GRUPNA.toString() + " karata: ");
        int kolikoGrupnih= scn.nextInt();
        scn.nextLine();

        System.out.println("Cena u $: ");
        double cenaGrupnih = scn.nextDouble();
        scn.nextLine();

        System.out.println("Koliko ce biti " + VrstaKarte.INDIVIDUALNA.toString() + " karata: ");
        int kolikoIndividualna= scn.nextInt();
        scn.nextLine();

        System.out.println("Cena u $: ");
        double cenaIndividualna= scn.nextDouble();
        scn.nextLine();

        File file = new File(DOGADJAJ_CENA_KARTE);


        try (FileWriter fw = new FileWriter(file, true)) {

            fw.write(id + "," +
                    VrstaKarte.PORODICNA + "," +
                    kolikoPorodicnih + "," +
                    cenaPorodicnih + "\n");

            fw.write(id + "," +
                    VrstaKarte.GRUPNA + "," +
                    kolikoGrupnih + "," +
                    cenaGrupnih + "\n");

            fw.write(id + "," +
                    VrstaKarte.INDIVIDUALNA + "," +
                    kolikoIndividualna + "," +
                    cenaIndividualna + "\n");

            System.out.println("Cene karata uspesno sacuvane!");

        } catch (IOException e) {
            System.out.println("Greska pri upisu u fajl!");
        }
    }


}


