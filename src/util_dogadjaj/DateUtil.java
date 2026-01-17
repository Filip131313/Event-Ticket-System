package util_dogadjaj;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static LocalDate parseToLocalDate(String input) {
        return LocalDate.parse(input, FORMATTER);
    }

    public static String format(LocalDate date) {
        return date.format(FORMATTER);
    }

    public static boolean isValid(String input) {
        try {
            parseToLocalDate(input);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
