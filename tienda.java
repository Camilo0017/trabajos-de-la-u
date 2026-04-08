import java.util.Scanner;

public class tienda {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el monto de la compra");
        double monto = sc.nextDouble();

        if (monto > 100000) {
            System.out.println("Tiene un descuento del 10% por compras superiores");
        }
        else {
            System.out.println("Debe pagar normal el producto");
        }
    }
}