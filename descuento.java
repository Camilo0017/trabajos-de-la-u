import java.util.Scanner;

public class descuento {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dc=0, df=0, f=0;
        Double c = 0.0, m = 0.0, cd = 0.0;
        System.out.println("Ingrese el monto de la compra para el descuento");
        m = sc.nextDouble();
        System.out.println("Ingrese el valor del descuento por compra");
        dc = sc.nextInt();
        System.out.println("Ingrese el valor del descuento por ususario frecuente ");
        df = sc.nextInt();
        System.out.println("Ingrese la compra realizada ");
        c = sc.nextDouble();
        System.out.println("el usuario es frecuente 1) Sí. , 2) No ");
        f = sc.nextInt();

        if (c >= m) {
            cd = c - ((c * dc) / 100);
            if (f == 1) {
                
                cd = cd - ((cd * df) / 100);
                
            }
            
        }
        System.out.println("El total a pagar es; "+ cd);
    }
}