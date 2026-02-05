import java.util.Scanner;

public class PromedioEstudiantes {

    public static void main(String[] args) {

        // Definición de variables
        float notaDeACD, notaDosDeACD, notaDeAPE, notaDosDeAPE;
        float notaDeAA, notaDosDeAA, notaDelPonderado;
        float notaDelPortafolioDigital, notaDelExamen;
        float notaFinalDeACD, notaFinalDeAPE, notaFinalDeAA, notaDeES;
        float promedio = 0, acumulador = 0;
        String escala;
        int estudiantes;

        Scanner sc = new Scanner(System.in);

        // Entrada: número de estudiantes
        System.out.println("¿De cuántos estudiantes desea calcular el promedio?");
        estudiantes = sc.nextInt();

        // Bucle para procesar cada estudiante
        for (int n = 1; n <= estudiantes; n++) {

            System.out.println("========================================");
            System.out.println("Promedio del estudiante " + n);
            System.out.println("========================================");

            // ACD
            System.out.println("Ingrese la nota del primer ACD del estudiante " + n + ":");
            notaDeACD = sc.nextFloat();
            while (notaDeACD < 0 || notaDeACD > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDeACD = sc.nextFloat();
            }

            System.out.println("Ingrese la nota del segundo ACD del estudiante " + n + ":");
            notaDosDeACD = sc.nextFloat();
            while (notaDosDeACD < 0 || notaDosDeACD > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDosDeACD = sc.nextFloat();
            }

            // APE
            System.out.println("Ingrese la nota del primer APE del estudiante " + n + ":");
            notaDeAPE = sc.nextFloat();
            while (notaDeAPE < 0 || notaDeAPE > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDeAPE = sc.nextFloat();
            }

            System.out.println("Ingrese la nota del segundo APE del estudiante " + n + ":");
            notaDosDeAPE = sc.nextFloat();
            while (notaDosDeAPE < 0 || notaDosDeAPE > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDosDeAPE = sc.nextFloat();
            }

            // AA
            System.out.println("Ingrese la nota del primer AA del estudiante " + n + ":");
            notaDeAA = sc.nextFloat();
            while (notaDeAA < 0 || notaDeAA > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDeAA = sc.nextFloat();
            }

            System.out.println("Ingrese la nota del segundo AA del estudiante " + n + ":");
            notaDosDeAA = sc.nextFloat();
            while (notaDosDeAA < 0 || notaDosDeAA > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDosDeAA = sc.nextFloat();
            }

            // Portafolio
            System.out.println("Ingrese la nota del portafolio digital del estudiante " + n + ":");
            notaDelPortafolioDigital = sc.nextFloat();
            while (notaDelPortafolioDigital < 0 || notaDelPortafolioDigital > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDelPortafolioDigital = sc.nextFloat();
            }

            // Examen
            System.out.println("Ingrese la nota del examen del estudiante " + n + ":");
            notaDelExamen = sc.nextFloat();
            while (notaDelExamen < 0 || notaDelExamen > 10) {
                System.out.println("La nota debe ser de 0 a 10, ingrese nuevamente:");
                notaDelExamen = sc.nextFloat();
            }

            // Proceso
            notaFinalDeACD = ((notaDeACD + notaDosDeACD) / 2) * 0.2f;
            notaFinalDeAPE = ((notaDeAPE + notaDosDeAPE) / 2) * 0.25f;
            notaFinalDeAA = ((notaDeAA + notaDosDeAA) / 2) * 0.2f;
            notaDeES = (notaDelPortafolioDigital * 0.4f + notaDelExamen * 0.6f) * 0.35f;

            notaDelPonderado = notaFinalDeACD + notaFinalDeAPE + notaFinalDeAA + notaDeES;

            // Escala cualitativa
            if (notaDelPonderado >= 9) {
                escala = "Excelente :)";
            } else if (notaDelPonderado >= 7) {
                escala = "Buena :)";
            } else if (notaDelPonderado >= 5) {
                escala = "Regular :(";
            } else {
                escala = "Deficiente :(";
            }

            // Salida
            System.out.println("========================================");
            System.out.printf("La nota final de ACD del estudiante %d es: %.2f%n", n, notaFinalDeACD);
            System.out.printf("La nota final de APE del estudiante %d es: %.2f%n", n, notaFinalDeAPE);
            System.out.printf("La nota final de AA del estudiante %d es: %.2f%n", n, notaFinalDeAA);
            System.out.printf(
                    "La nota final del ponderado del estudiante %d es: %.2f%nLa nota cualitativa es: %s%n",
                    n, notaDelPonderado, escala);

            // Acumulador
            acumulador += notaDelPonderado;
        }

        // Promedio general
        promedio = acumulador / estudiantes;
        System.out.println("========================================");
        System.out.printf("El promedio de los %d estudiantes es de: %.2f%n", estudiantes, promedio);

        sc.close();
    }
}
