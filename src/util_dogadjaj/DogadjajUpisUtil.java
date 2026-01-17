package util_dogadjaj;

import dogadjaj.Dogadjaj;
import dogadjaj.Mesto;

import java.io.*;
import java.time.LocalDate;
import java.util.List;

public class DogadjajUpisUtil {

    private static final String DOGADJAJ_FILE = "src/data/dogadjaj.csv";


    public static void upisIProveraIdDogadjaj(int id, String nazivDogadjaja, LocalDate datumPocetka,
                                              LocalDate datumKraja, List<String> sadrzajZaSvakiDan, Mesto mesto){


        File file = new File(DOGADJAJ_FILE);

        boolean postojiId = false;

        if(file.exists()){
            try(BufferedReader bs = new BufferedReader(new FileReader(file))){
                String linija;

                while ((linija = bs.readLine()) != null) {
                    String[] podaci = linija.split(",");

                    if (Integer.parseInt(podaci[0].trim()) == id) {
                        postojiId = true;
                        break;
                    }
                }


            }catch (IOException e) {
                System.out.println("Greska pri ocitavanju fajla");
            }catch (NumberFormatException e){
                System.out.println("Greska sa brojem.");
            }
        }


        if (!postojiId) {

            Dogadjaj dogadjaj = new Dogadjaj(
                    id,
                    nazivDogadjaja,
                    datumPocetka,
                    datumKraja,
                    sadrzajZaSvakiDan,
                    mesto
            );

            CenaKarataDogadjajaUtil.mainCenaKarata(id);

            try (FileWriter fw = new FileWriter(DOGADJAJ_FILE, true)) {
                fw.write(dogadjaj.toCsv() + "\n");
                System.out.println("Dogadjaj uspesno upisan u fajl!");
            } catch (IOException e) {
                System.out.println("Neuspesna radnja.");
            }

        } else {
            System.out.println("Postoji taj ID, probaj opet.");
        }
    }

    public static void pretragaDogadjajaUtil(){

        File file = new File(DOGADJAJ_FILE);

        if(file.exists()){
            try(BufferedReader br = new BufferedReader(new FileReader(file))){
                String linija;

                while ((linija = br.readLine()) != null){
                    String[] podaci = linija.substring(1).split(",");
                    System.out.println("--------------------");
                    System.out.println("Dogadjaj: " + podaci[1]);
                    System.out.println("Datum Pocetka: " + podaci[2]);
                    System.out.println("Datum Kraja: " + podaci[3]);
                    System.out.println("Sadrzaj za svaki dan: " + podaci[4]);
                    System.out.println("Mesto gde se odrzava: " + podaci[5]);
                    System.out.println("--------------------");
                }

            }catch (IOException e){
                System.out.println("Greska pri ocitavanju fajla dogadjaj.csv");
            }
        }
    }

}
