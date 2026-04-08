import java.util.Scanner;

public class genero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0, am = 0, af = 0;
        String g = "";
        n = CantidadPersonas(sc);
        Validargenero(n, g, am, af, sc);
    }

    public static int CantidadPersonas(Scanner sc) {
        int n = 0;
        System.out.println("Ingrese la cantidad de personas");
        n = sc.nextInt();
        return n;
    }

    public static void Validargenero(int n, String g, int am, int af, Scanner sc) {
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese su género M) Masculino , F) Femenino");
            g = sc.next();
            if (g.equalsIgnoreCase("M")) {
                am++;
            } else {
                af++;
            }
        }
        System.out.println("La cantida del género Masculino son: " + am);
        System.out.println("La cantidad del género Femenino es: " + af);
    }

}