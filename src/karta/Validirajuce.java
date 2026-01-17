package karta;

import java.time.LocalDate;

public interface Validirajuce {

    boolean validiraj(String brojTelefona, LocalDate danasnjiDatum);
    boolean aktiviraj(String brojTelefona);
}
