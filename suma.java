import java.util.Scanner;

public class suma {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int N;
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese el número" + (i + 1) + " : ");
            N = leer.nextInt();
            suma = suma + N;
        }
        System.out.println("La suma total es de:" + suma);

        if (suma % 2 == 0) {
            System.out.println("La suma es PAR");
        }   else {
            System.out.println("La suma es IMPAR");
        }
    }
    
}
