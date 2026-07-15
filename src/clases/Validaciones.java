package clases;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public final class Validaciones {

    private static final BigDecimal PRECIO_MAXIMO
            = new BigDecimal("9999999999999.99");

    private static final Pattern PATRON_CORREO
            = Pattern.compile(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            );

    private Validaciones() {
    }

    public static String normalizarTexto(String texto) {
        if (texto == null) {
            return "";
        }

        return texto
                .trim()
                .replaceAll("\\s+", " ");
    }

    public static String validarTextoObligatorio(
            String texto,
            String nombreCampo,
            int longitudMaxima
    ) {
        String textoNormalizado
                = normalizarTexto(texto);

        if (textoNormalizado.isEmpty()) {
            throw new IllegalArgumentException(
                    "El campo '" + nombreCampo
                    + "' es obligatorio."
            );
        }

        if (textoNormalizado.length() > longitudMaxima) {
            throw new IllegalArgumentException(
                    "El campo '" + nombreCampo
                    + "' no puede superar "
                    + longitudMaxima
                    + " caracteres."
            );
        }

        return textoNormalizado;
    }

    public static String validarMarcaModelo(
            String texto,
            String nombreCampo
    ) {
        String textoNormalizado
                = validarTextoObligatorio(
                        texto,
                        nombreCampo,
                        50
                );

        for (int i = 0;
                i < textoNormalizado.length();
                i++) {

            char caracter
                    = textoNormalizado.charAt(i);

            if (Character.isISOControl(caracter)) {
                throw new IllegalArgumentException(
                        "El campo '" + nombreCampo
                        + "' contiene caracteres no válidos."
                );
            }
        }

        return textoNormalizado;
    }

    public static BigDecimal convertirPrecio(
            String textoPrecio
    ) {
        if (textoPrecio == null) {
            throw new IllegalArgumentException(
                    "El campo 'Precio' es obligatorio."
            );
        }

        String precioNormalizado
                = textoPrecio
                        .trim()
                        .replace(",", ".");

        if (precioNormalizado.isEmpty()) {
            throw new IllegalArgumentException(
                    "El campo 'Precio' es obligatorio."
            );
        }

        if (!precioNormalizado.matches(
                "\\d+(\\.\\d{1,2})?"
        )) {
            throw new IllegalArgumentException(
                    "El precio debe ser numérico "
                    + "y puede tener hasta dos decimales."
            );
        }

        try {
            BigDecimal precio
                    = new BigDecimal(precioNormalizado);

            if (precio.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                        "El precio debe ser mayor que cero."
                );
            }

            if (precio.compareTo(PRECIO_MAXIMO) > 0) {
                throw new IllegalArgumentException(
                        "El precio máximo permitido es "
                        + PRECIO_MAXIMO.toPlainString()
                        + "."
                );
            }

            return precio.setScale(2);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "El precio ingresado no es válido."
            );
        }
    }

    public static void validarStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException(
                    "El stock no puede ser negativo."
            );
        }
    }

    public static void validarCantidadVenta(
            int cantidad
    ) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de venta debe ser "
                    + "mayor que cero."
            );
        }
    }

    public static boolean validarCorreoElectronico(
            String correo
    ) {
        String correoNormalizado
                = normalizarTexto(correo);

        return !correoNormalizado.isEmpty()
                && PATRON_CORREO
                        .matcher(correoNormalizado)
                        .matches();
    }

    public static String validarNombre(
            String texto,
            String nombreCampo
    ) {
        String textoNormalizado
                = validarTextoObligatorio(
                        texto,
                        nombreCampo,
                        50
                );

        if (!textoNormalizado.matches(
                "[\\p{L}][\\p{L} .'-]*"
        )) {
            throw new IllegalArgumentException(
                    "El campo '" + nombreCampo
                    + "' contiene caracteres no válidos."
            );
        }

        return textoNormalizado;
    }

    public static String validarCodigoPostal(
            String codigoPostal
    ) {
        String cpNormalizado
                = normalizarTexto(codigoPostal);

        if (!cpNormalizado.matches("\\d{5}")) {
            throw new IllegalArgumentException(
                    "El código postal debe contener "
                    + "exactamente 5 dígitos."
            );
        }

        return cpNormalizado;
    }

    public static int convertirNumeroExterior(
            String textoNumero
    ) {
        String numeroNormalizado
                = normalizarTexto(textoNumero)
                        .toLowerCase()
                        .replace(" ", "")
                        .replace(".", "");

        if (numeroNormalizado.equals("s/n")
                || numeroNormalizado.equals("sn")) {
            return 0;
        }

        if (!numeroNormalizado.matches("\\d+")) {
            throw new IllegalArgumentException(
                    "El número exterior debe ser un número "
                    + "entero no negativo o S/N."
            );
        }

        try {
            long numero
                    = Long.parseLong(numeroNormalizado);

            if (numero > Integer.MAX_VALUE) {
                throw new IllegalArgumentException(
                        "El número exterior es demasiado grande."
                );
            }

            return (int) numero;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "El número exterior no es válido."
            );
        }
    }

    public static String normalizarNumeroTarjeta(
            String numeroTarjeta
    ) {
        if (numeroTarjeta == null) {
            return "";
        }

        return numeroTarjeta
                .trim()
                .replaceAll("[\\s-]", "");
    }

    public static String validarNumeroTarjeta(
            String numeroTarjeta
    ) {
        String numeroNormalizado
                = normalizarNumeroTarjeta(
                        numeroTarjeta
                );

        if (!numeroNormalizado.matches("\\d{16}")) {
            throw new IllegalArgumentException(
                    "El número de tarjeta debe contener "
                    + "exactamente 16 dígitos."
            );
        }

        return numeroNormalizado;
    }

    public static String validarBanco(
            String banco
    ) {
        return validarTextoObligatorio(
                banco,
                "Banco",
                30
        );
    }
}
