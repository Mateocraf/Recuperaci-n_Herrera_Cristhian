package bibliotecas;

import java.util.Arrays;
import java.util.Random;

// Cristhian Herrera - Biblioteca de operaciones con notas.
public class Estadistica {

    // Genera notas enteras entre 0 y 20.
    public static int[] generarNotas(int cantidad) {
        Random azar = new Random();
        int[] notas = new int[cantidad];
        for (int i = 0; i < notas.length; i++) {
            notas[i] = azar.nextInt(21);
        }
        return notas;
    }

    public static double promedio(int[] notas) {
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return (double) suma / notas.length;
    }

    public static int maximo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        int ultimaPosicion = ordenadas.length - 1;
        return ordenadas[ultimaPosicion];
    }

    public static int minimo(int[] notas) {
        int[] ordenadas = ordenar(notas);
        return ordenadas[0];
    }

    public static int aprobados(int[] notas) {
        int cantidad = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 14) {
                cantidad++;
            }
        }
        return cantidad;
    }

    // Crea una copia ordenada y conserva el arreglo original.
    public static int[] ordenar(int[] notas) {
        int[] copia = Arrays.copyOf(notas, notas.length);
        Arrays.sort(copia);
        return copia;
    }

    // Devuelve la nota del centro o el promedio de las dos centrales.
    // Recibe al menos una nota. 
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/util/Arrays.html
    public static double mediana(int[] notas) {
        int[] ordenadas = ordenar(notas);
        int centro = ordenadas.length / 2;

        if (ordenadas.length % 2 == 0) {
            double anterior = ordenadas[centro - 1];
            return (anterior + ordenadas[centro]) / 2;
        }
        return ordenadas[centro];
    }

    // Devuelve true si la nota aparece en la copia ordenada.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/util/Arrays.html#binarySearch(int%5B%5D,int)
    public static boolean existeNota(int[] notas, int nota) {
        int[] ordenadas = ordenar(notas);
        int posicion = Arrays.binarySearch(ordenadas, nota);
        return posicion >= 0;
    }
}
