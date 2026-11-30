import bibliotecas.Estadistica;
import bibliotecas.Fechas;
import bibliotecas.Matematicas;
import bibliotecas.Texto;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

// Cristhian Herrera - Menu para probar las cuatro bibliotecas propias.
public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Seleccione una opcion: ", 1, 5);

            switch (opcion) {
                case 1:
                    probarMatematicas(sc);
                    break;
                case 2:
                    probarTexto(sc);
                    break;
                case 3:
                    probarEstadistica(sc);
                    break;
                case 4:
                    probarFechas(sc);
                    break;
                case 5:
                    System.out.println("Programa finalizado.");
                    break;
            }
        } while (opcion != 5);

        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n=== MENU DE BIBLIOTECAS ===");
        System.out.println("1. Matematicas");
        System.out.println("2. Texto");
        System.out.println("3. Estadistica");
        System.out.println("4. Fechas");
        System.out.println("5. Salir");
    }

    public static void probarMatematicas(Scanner sc) {
        System.out.println("\n--- Matematicas ---");
        double numero = leerDecimal(sc, "Numero para el valor absoluto (use punto decimal): ");
        int entero = leerEntero(sc, "Entero para el factorial (0 a 20): ", 0, 20);

        System.out.println("Valor absoluto: " + Matematicas.valorAbsoluto(numero));
        System.out.printf("Factorial de %d: %d%n", entero, Matematicas.factorial(entero));
    }

    public static void probarTexto(Scanner sc) {
        System.out.println("\n--- Texto ---");
        String frase = leerTexto(sc, "Escriba una frase: ");
        String buscado = leerTexto(sc, "Fragmento que desea reemplazar: ");
        System.out.print("Fragmento nuevo (Enter para eliminarlo): ");
        String nuevo = sc.nextLine();

        System.out.println("Cantidad de vocales: " + Texto.contarVocales(frase));
        System.out.println("Texto resultante: " + Texto.reemplazar(frase, buscado, nuevo));
    }

    public static void probarEstadistica(Scanner sc) {
        System.out.println("\n--- Estadistica ---");
        int cantidad = leerEntero(sc, "Cantidad de notas (1 a 1000): ", 1, 1000);
        int[] notas = new int[cantidad];

        for (int i = 0; i < notas.length; i++) {
            notas[i] = leerEntero(sc, "Nota " + (i + 1) + " (0 a 20): ", 0, 20);
        }

        int buscada = leerEntero(sc, "Nota que desea buscar (0 a 20): ", 0, 20);
        System.out.printf(Locale.US, "Mediana: %.2f%n", Estadistica.mediana(notas));
        if (Estadistica.existeNota(notas, buscada)) {
            System.out.printf("La nota %d si esta en la lista.%n", buscada);
        } else {
            System.out.printf("La nota %d no esta en la lista.%n", buscada);
        }
    }

    public static void probarFechas(Scanner sc) {
        System.out.println("\n--- Fechas ---");
        int anio = leerEntero(sc, "Ano (1 a 9999): ", 1, 9999);
        int mes = leerEntero(sc, "Mes (1 a 12): ", 1, 12);
        int ultimoDia = LocalDate.of(anio, mes, 1).lengthOfMonth();
        int dia = leerEntero(sc, "Dia (1 a " + ultimoDia + "): ", 1, ultimoDia);
        LocalDate fecha = LocalDate.of(anio, mes, dia);

        // Limites para que la fecha final quede entre enero del ano 1 y diciembre de 9999.
        int mesesTranscurridos = (anio - 1) * 12 + (mes - 1);
        int mesesRestantes = (9999 - anio) * 12 + (12 - mes);
        int meses = leerEntero(sc, "Meses que desea sumar (negativo para restar): ",
                -mesesTranscurridos, mesesRestantes);

        if (Fechas.esBisiesto(anio)) {
            System.out.printf("El ano %d es bisiesto.%n", anio);
        } else {
            System.out.printf("El ano %d no es bisiesto.%n", anio);
        }

        LocalDate resultado = Fechas.sumarMeses(fecha, meses);
        System.out.println("Fecha resultante: " + Fechas.formatear(resultado));
    }

    // Repite la lectura hasta recibir un unico entero dentro del intervalo indicado.
    public static int leerEntero(Scanner sc, String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int numero = sc.nextInt();
                String sobrante = sc.nextLine().trim();
                if (sobrante.isEmpty() && numero >= minimo && numero <= maximo) {
                    return numero;
                }
            } else {
                sc.nextLine();
            }
            System.out.printf("Ingrese un solo entero entre %d y %d.%n", minimo, maximo);
        }
    }

    public static double leerDecimal(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (sc.hasNextDouble()) {
                double numero = sc.nextDouble();
                String sobrante = sc.nextLine().trim();
                if (sobrante.isEmpty() && Double.isFinite(numero)) {
                    return numero;
                }
            } else {
                sc.nextLine();
            }
            System.out.println("Ingrese un solo numero finito. Use punto para los decimales.");
        }
    }

    public static String leerTexto(Scanner sc, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine();
            if (texto.trim().isEmpty()) {
                System.out.println("Ingrese un texto con al menos un caracter distinto de un espacio.");
            }
        } while (texto.trim().isEmpty());
        return texto;
    }
}
