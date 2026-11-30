package bibliotecas;

import java.util.Locale;

// Cristhian Herrera - Biblioteca de operaciones con cadenas.
public class Texto {

    public static String mayusculas(String texto) {
        return texto.toUpperCase();
    }

    public static String minusculas(String texto) {
        return texto.toLowerCase();
    }

    public static int contarCaracteres(String texto) {
        return texto.length();
    }

    public static String invertir(String texto) {
        StringBuilder cadena = new StringBuilder(texto);
        cadena.reverse();
        return cadena.toString();
    }

    // Cuenta vocales simples, con tilde y con dieresis. Usa String.toLowerCase y String.charAt.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/lang/String.html
    public static int contarVocales(String texto) {
        String textoMinusculas = texto.toLowerCase(Locale.ROOT);
        int total = 0;

        for (int i = 0; i < textoMinusculas.length(); i++) {
            char letra = textoMinusculas.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'
                    || letra == '\u00e1' || letra == '\u00e9' || letra == '\u00ed' || letra == '\u00f3'
                    || letra == '\u00fa' || letra == '\u00fc') {
                total++;
            }
        }
        return total;
    }

    // Cambia todas las apariciones del fragmento buscado. Usa String.replace.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#replace(java.lang.CharSequence,java.lang.CharSequence)
    public static String reemplazar(String texto, String buscado, String nuevo) {
        return texto.replace(buscado, nuevo);
    }
}
