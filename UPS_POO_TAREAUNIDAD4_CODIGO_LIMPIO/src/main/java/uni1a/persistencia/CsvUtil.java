package uni1a.persistencia;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Formato: campos separados por ';', items de lista por '|' y subcampos por ','.
 * Esos tres caracteres se reemplazan por espacios al escribir para no romper el formato.
 */
final class CsvUtil {

    static final String SEPARADOR_CAMPOS = ";";
    static final String SEPARADOR_ITEMS = "|";
    static final String SEPARADOR_SUBCAMPOS = ",";

    private CsvUtil() {
    }

    static String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace(';', ' ').replace('|', ' ').replace(',', ' ').trim();
    }

    static String unirSubcampos(String... subcampos) {
        return Arrays.stream(subcampos)
                .map(CsvUtil::limpiar)
                .reduce((a, b) -> a + SEPARADOR_SUBCAMPOS + b)
                .orElse("");
    }

    static String unirItems(List<String> items) {
        return String.join(SEPARADOR_ITEMS, items);
    }

    static String[] dividirCampos(String linea) {
        return linea.split(SEPARADOR_CAMPOS, -1);
    }

    /** Convierte "a,b|c,d" en [[a,b],[c,d]]; un campo vacío da una lista vacía. */
    static List<String[]> dividirItems(String campo) {
        List<String[]> items = new ArrayList<>();
        if (campo.isBlank()) {
            return items;
        }
        for (String item : campo.split("\\|", -1)) {
            items.add(item.split(SEPARADOR_SUBCAMPOS, -1));
        }
        return items;
    }
}
