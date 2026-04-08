import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opt;
        double n1, n2;

        System.out.println("Ingrese Numero 1: ");
        n1 = ValidarDecimal(sc);

        System.out.println("Ingrese Numero 2: ");
        n2 = ValidarDecimal(sc);

        System.out.println("Que operación desea realizar. 1. Suma.  2. Resta.   3. Multiplicación.  4. Dividir. ");
        opt = ValoresEnteros(sc);

        switch (opt) {
            case 1:
                suma(n1, n2);
                break;

            case 2:
                resta(n1, n2);
                break;

            case 3:
                multiplicacion(n1, n2);
                break;

            case 4:
                division(n1, n2);
                break;

            default:
                System.out.println("Esa opción no existe");
                break;
        }

    }

    static void suma(double n1, double n2) {
        System.out.println("La suma es: " + (n1 + n2));

    }

    static void resta(double n1, double n2) {
        System.out.println("La resta es: " + (n1 - n2));
    }

    static void multiplicacion(double n1, double n2) {
        System.out.println("La multiplicación es: " + (n1 * n2));
    }

    static void division(double n1, double n2) {
        System.out.println("La división es: " + (n1 / n2));
    }
    public static int ValoresEnteros (Scanner sc) {
        while (!sc.hasNext()) {
            System.out.println("Debes digitar un número, no letras.");
            sc.nextLine();
        }
    return sc.nextInt();
    }

    public static Double ValidarDecimal (Scanner sc){
        while (!sc.hasNextDouble()) {
            System.out.println("Debes digitar un número, no letras.");
        }
        return sc.nextDouble();
    }
}