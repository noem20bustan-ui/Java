import java.util.Scanner;

public class operacionConMatrices {
  public static void main(String[] args) {
    
        int[][] matrizA = new int[2][3];
        int[][] matrizB = new int[2][3];
        int[][] resultado;

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese los valores para la matriz A:");
        completarMatrices(matrizA, sc);

        System.out.println("\nIngrese los valores para la matriz B:");
        completarMatrices(matrizB, sc);

        resultado = sumaDeLaMatriz(matrizA, matrizB);
        System.out.println("\nEl resultado de la suma es:");
        mostrarResultado(resultado);

        resultado = restaDeLaMatriz(matrizA, matrizB);
        System.out.println("\nEl resultado de la resta es:");
        mostrarResultado(resultado);

        resultado = multiplicacionDeLaMatriz(matrizA, matrizB);
        System.out.println("\nEl resultado de la multiplicación es:");
        mostrarResultado(resultado);
    }
  // completar la matriz
    public static void completarMatrices(int[][] matriz, Scanner sc) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("Posicione [%d][%d]: ", i, j);

                matriz[i][j] = sc.nextInt();
            }
        }
    }

    //  sumar matrices
    public static int[][] sumaDeLaMatriz(int[][] a, int[][] b) {
        int[][] suma = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                suma[i][j] = a[i][j] + b[i][j];
            }
        }
        return suma;
    }

    // restar matrices
    public static int[][] restaDeLaMatriz(int[][] a, int[][] b) {
        int[][] resta = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                resta[i][j] = a[i][j] - b[i][j];
            }
        }
        return resta;
    }

    // multiplicar matrices elemento * elemento
    public static int[][] multiplicacionDeLaMatriz(int[][] a, int[][] b) {
        int[][] multiplicacion = new int[2][3];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                multiplicacion[i][j] = a[i][j] * b[i][j];
            }
        }
        return multiplicacion;
    }

    //  mostrar el resultado
    public static void mostrarResultado(int[][] matriz) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("Fila %d, Columna %d =%d\n", i, j, matriz[i][j] );
            }
            System.out.println();
        }
    }
  }

  
