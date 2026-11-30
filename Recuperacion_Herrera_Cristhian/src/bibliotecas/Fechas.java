package bibliotecas;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

// Cristhian Herrera - Biblioteca de operaciones con fechas.
public class Fechas {

    public static int calcularEdad(LocalDate nacimiento) {
        LocalDate hoy = LocalDate.now();
        Period tiempo = Period.between(nacimiento, hoy);
        return tiempo.getYears();
    }

    public static long diasVividos(LocalDate nacimiento) {
        LocalDate hoy = LocalDate.now();
        return ChronoUnit.DAYS.between(nacimiento, hoy);
    }

    public static String diaSemana(LocalDate fecha) {
        String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        DayOfWeek dia = fecha.getDayOfWeek();
        int posicion = dia.getValue() - 1;
        return dias[posicion];
    }

    public static String formatear(LocalDate fecha) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(formato);
    }

    public static LocalDate sumarDias(LocalDate fecha, int dias) {
        return fecha.plusDays(dias);
    }

    // Indica si el ano es bisiesto. 
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/time/LocalDate.html#isLeapYear()
    public static boolean esBisiesto(int anio) {
        LocalDate primerDia = LocalDate.of(anio, 1, 1);
        return primerDia.isLeapYear();
    }

    // Desplaza la fecha la cantidad indicada de meses. 
    // Si el dia no existe en el nuevo mes, devuelve el ultimo dia de ese mes.
    // Fuente: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/time/LocalDate.html#plusMonths(long)
    public static LocalDate sumarMeses(LocalDate fecha, int meses) {
        return fecha.plusMonths(meses);
    }
}
