package taller;

import java.util.Scanner;

public class catorveavoejercicio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double [] compras = new double[4];
        int contadorDescuento = 0, contadorSinDescuento = 0, n = 0;
        double valor = 0.0, suma = 0.0, totalP = 0.0, valorDescuento = 0.0, valorSinDescuento = 0.0; 
        System.out.println("Cuantas Personas van a ingresar");
        n = sc.nextInt();
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < 4; i++) {
             switch (i) {
            case 0:
                System.out.println("Ingrese el valor de la plancha");
                valor = sc.nextDouble();
                break;
            case 1:
                System.out.println("Ingrese el valor de la licuadora");
                valor = sc.nextDouble();
                break;
            case 2:
                System.out.println("Ingrese el valor de la lavadora");
                valor = sc.nextDouble();
                break;
            default:
                System.out.println("Ingrese el valor de la cocina");
                valor = sc.nextDouble();
                break;
        }
        compras [i] = valor;
        }
       for (int i = 0; i < compras.length; i++) {
        suma = suma + compras[i];
       }
       if (suma > 99999) {
        totalP = suma - (suma * 0.17);
        contadorDescuento++;
        valorDescuento = valorDescuento + totalP;
       } else {
        totalP = suma;
        contadorSinDescuento++;
        valorSinDescuento = valorSinDescuento + totalP;
       }
        System.out.println("El total de la compra fue: " + suma);
       if (suma > 99999) {
        System.out.println("Con el descuento del 17%");
       } else {
        System.out.println("Sin descuento");
    } System.out.println("El total a pagar es: " + totalP);
        }   System.out.println("");
    } 
}
