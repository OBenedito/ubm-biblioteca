package biblioteca.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public final class Datas {

    public static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Datas() {
    }

    public static String formatar(LocalDate data) {
        return data.format(FORMATO);
    }

    public static LocalDate ler(String texto) {
        return LocalDate.parse(texto, FORMATO);
    }
}