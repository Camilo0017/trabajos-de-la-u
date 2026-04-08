import java.util.Scanner;

public class estudiante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nota");
        double nota = sc.nextDouble();

        if (nota >= 30) {
            System.out.println("Felicidades, aprobó");
        }
        else {
            System.out.println("Debe repetir el curso");
        }
    }
    
}
