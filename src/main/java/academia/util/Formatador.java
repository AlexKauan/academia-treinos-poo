package academia.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class Formatador {

    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Formatador() {
    }

    public static String data(LocalDate data) {
        return data.format(FORMATO_DATA);
    }

    public static String moeda(double valor) {
        return String.format("R$ %.2f", valor);
    }
}
