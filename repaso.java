import java.util.Scanner;

public class repaso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.println("Cuántos número desea sumar?");
        n = sc.nextInt();
        Double suma = 0.0;
        suma = Suma(n, sc);
        System.out.println("La suma de los número es: " + suma);
        ValidarSuma(suma);

        
    } public static double Suma (int n, Scanner sc) {
        double suma = 0.0;
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese el número " + (i + 1));
            suma = suma + sc.nextDouble();
        } return suma;
    } public static void ValidarSuma(Double suma){
        if (suma %2 == 0) {
            System.out.println("La suma es par");
        }
        else {
            System.out.println("La suma es impar");
        }
    }
}
