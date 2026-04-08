import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
     System.out.println("¿Qué temperatura hay alrededor?");
     double aire = sc.nextDouble();

     if (aire > 25) {
        System.out.println("Encendido");
     }
     else {
        System.out.println("Apagado");
     }
    }
}
