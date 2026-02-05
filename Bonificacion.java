import java.util.Scanner;
public class Bonificacion{
  
    public static void main(String args[]){

      Scanner teclado = new Scanner(System.in);
      double salario, añosDeAntiguedad, bonificacion;
      
      System.out.println("Ingrese el salario del empleado:");
      salario = teclado.nextInt();
      System.out.println("Ingrese los años de antiguaedad en la empresa");
      añosDeAntiguedad = teclado.nextInt();

      if(añosDeAntiguedad <5){
        bonificacion = salario  * 0.05;
      }else if(añosDeAntiguedad >=5 && añosDeAntiguedad < 10){
        bonificacion = salario  * 0.1;
      }else if(añosDeAntiguedad >=10 && añosDeAntiguedad <15){
        bonificacion = salario  * 0.15;
      }else if(añosDeAntiguedad >=15 && añosDeAntiguedad <20){
        bonificacion = salario  * 0.2;
      }else if(añosDeAntiguedad >=20 && añosDeAntiguedad <25){
        bonificacion = salario  * 0.25;
      }else if(añosDeAntiguedad >=25 && añosDeAntiguedad <30){
        bonificacion = salario  * 0.35;
      }else{
        bonificacion = salario  * 0.5;
      }
      System.out.println("La bonificacion que recive el empleado es de:" + bonificacion);
    }      
      
}
