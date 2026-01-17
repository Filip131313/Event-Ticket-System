package ui_korisnik;
import util_korisnik.CsvProveraKorisnika;
import util_korisnik.KojiKorisnik;

public class KorisnikUI {

    protected static void korisnikRegistracija(KojiKorisnik korisnik){

        switch (korisnik){
            case CLAN -> CsvProveraKorisnika.mainMethodRegistracija(KojiKorisnik.CLAN);
            case ORGANIZATOR -> CsvProveraKorisnika.mainMethodRegistracija(KojiKorisnik.ORGANIZATOR);
            case VALIDATOR -> CsvProveraKorisnika.mainMethodRegistracija(KojiKorisnik.VALIDATOR);
        }


    }

    protected static void korisnikPrijava(KojiKorisnik korisnik){

        switch (korisnik) {
            case CLAN -> CsvProveraKorisnika.mainMethodProvera(KojiKorisnik.CLAN);
            case ORGANIZATOR -> CsvProveraKorisnika.mainMethodProvera(KojiKorisnik.ORGANIZATOR);
            case VALIDATOR -> CsvProveraKorisnika.mainMethodProvera(KojiKorisnik.VALIDATOR);
        }

    }
}
