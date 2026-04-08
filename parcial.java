import java.util.Scanner;

public class parcial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese su nombre");
        String nombre = sc.nextLine();

        System.out.println("Que tipo de cliente es: 1) Estudiante. 2) Cliente Frecuente. 3) Cliente normal");
        int tipoCliente = sc.nextInt();

        System.out.println("Ingrese el valor de la compra");
        double valorCompra = sc.nextDouble();

        double descuento = 0;

        if (valorCompra <= 100000) {
            System.out.println("Valor de compra invalido");
        } else { 
            if (tipoCliente == 1 && valorCompra >= 100000) {
                descuento = valorCompra * 0.15;
            } else if (tipoCliente == 2 && valorCompra >= 150000) {
                descuento = valorCompra * 0.20;
            } else {
                descuento = 0;
            }
        }

            double valorFinal = valorCompra - descuento;
            System.out.println("\n--- FACTURA");
            System.out.println("Nombre del cliente: " + nombre);
            System.out.println("Valor de la compra: $" + valorCompra);
            System.out.println("Descuento: $" + descuento);
            System.out.println("Total a pagar: $" + valorFinal);
        } 
    }
