package util_korisnik;

public interface CsvSerijalizacija<T> {

    String toCsv();
    T fromCsv(String linija);
}
