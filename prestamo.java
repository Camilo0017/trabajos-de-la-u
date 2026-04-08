import java.util.Scanner;

public class prestamo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int salamini = 2000000;

        System.out.println("Ingrese su salario: ");
        int salario = sc.nextInt();

        System.out.println("¿Tiene Historial crediticio?   1). Sí   2). No" );
        int hc = sc.nextInt();

        if (hc > 2 || hc < 1) {
            System.out.println("Datos Invalidos");
        } else if (salario >= (2 * salamini) + (0.5 * salamini)) {
            if (hc == 1) {
                System.out.println("Crédito aprobado con mejor tasa");
            } else {
                System.out.println("Crédito aprobado");
            }
        } else {
            System.out.println("crédito denegado");
        }

    }
}
