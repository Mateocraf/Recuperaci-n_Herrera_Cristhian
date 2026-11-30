package bibliotecas;

// Cristhian Herrera - Biblioteca de operaciones matematicas.
public class Matematicas {

    public static double sumar(double a, double b) {
        double resultado = a + b;
        return resultado;
    }

    public static double restar(double a, double b) {
        double resultado = a - b;
        return resultado;
    }

    public static double multiplicar(double a, double b) {
        double resultado = a * b;
        return resultado;
    }

    public static double dividir(double a, double b) {
        double resultado = 0;
        if (b != 0) {
            resultado = a / b;
        }
        return resultado;
    }

    public static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    public static double raiz(double numero) {
        return Math.sqrt(numero);
    }

    // Devuelve la distancia del numero al cero. 
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/lang/Math.html#abs(double)
    public static double valorAbsoluto(double numero) {
        return Math.abs(numero);
    }

    // Multiplica los enteros de 1 a numero. El factorial de 0 es 1.
    // Recibe un entero de 0 a 20 para que el resultado se pueda guardar en long.
    public static long factorial(int numero) {
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }
}
