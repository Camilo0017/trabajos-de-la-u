import java.util.Scanner;

public class parcial2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Ingrese su edad: ");
        int edad = sc.nextInt();

        System.out.println("Digite su promedio académico:  ");
        double promedio = sc.nextDouble();

        System.out.println("¿Tiene sanciones?   1) Sí.  2) No.");
        int sanciones = sc.nextInt();

        if (edad < 0 || promedio < 0 || promedio > 5) {
            System.out.println("Datos Inválidos");
        }   else if (edad < 16) {
            System.out.println("No se puede matricular");
        }   else if (promedio < 3.0) {
            System.out.println("No se puede matricular");
        }   else if (sanciones == 1) {
            System.out.println("No se puede matricular");
        }   else { System.out.println("Puede matricular");
    }
    } 
}