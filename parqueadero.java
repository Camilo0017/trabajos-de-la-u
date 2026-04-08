import java.util.Scanner;

public class parqueadero {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el tiempo en minutos");
        int tiempo = sc.nextInt();

        if (tiempo > 30) {
            System.out.println("Debe pagar");
        }
        else {
            System.out.println("No debe pagar");
        }
    }
}