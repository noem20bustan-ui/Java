import java.util.Scanner;
public class ParImpar {
    public static void main(String[] args) {
        int numero;
        Scanner pepe = new Scanner(System.in);
        System.out.println("Ingrese un numero entero");
        numero= pepe.nextInt();
        if( numero %2 == 1){
             System.out.println("El numero es impar");
        }else{
             System.out.println("El numero es par");
        }


    }
}