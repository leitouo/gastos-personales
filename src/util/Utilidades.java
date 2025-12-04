package util;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Clase con métodos utilitarios para formateo y validaciones.
 */
public class Utilidades {
    private static final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO"));
    private static final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Formatea un monto como moneda
     */
    public static String formatearMoneda(double monto) {
        return formatoMoneda.format(monto);
    }

    /**
     * Formatea una fecha
     */
    public static String formatearFecha(LocalDate fecha) {
        return fecha.format(formatoFecha);
    }

    /**
     * Valida que un texto no esté vacío
     */
    public static boolean validarTextoNoVacio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /**
     * Valida que un monto sea válido (positivo)
     */
    public static boolean validarMonto(double monto) {
        return monto > 0;
    }

    /**
     * Valida que un texto sea un número válido
     */
    public static boolean validarNumero(String texto) {
        if (!validarTextoNoVacio(texto)) {
            return false;
        }
        try {
            Double.parseDouble(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Convierte un texto a double
     */
    public static double textoADouble(String texto) {
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * Obtiene el primer día del mes actual
     */
    public static LocalDate primerDiaMesActual() {
        LocalDate hoy = LocalDate.now();
        return hoy.withDayOfMonth(1);
    }

    /**
     * Obtiene el último día del mes actual
     */
    public static LocalDate ultimoDiaMesActual() {
        LocalDate hoy = LocalDate.now();
        return hoy.withDayOfMonth(hoy.lengthOfMonth());
    }

    /**
     * Obtiene la fecha de hace N meses
     */
    public static LocalDate fechaHaceMeses(int meses) {
        return LocalDate.now().minusMonths(meses);
    }

    /**
     * Obtiene el primer día del año actual
     */
    public static LocalDate primerDiaAnioActual() {
        return LocalDate.now().withDayOfYear(1);
    }

    /**
     * Obtiene el último día del año actual
     */
    public static LocalDate ultimoDiaAnioActual() {
        LocalDate hoy = LocalDate.now();
        return hoy.withDayOfYear(hoy.lengthOfYear());
    }
}
