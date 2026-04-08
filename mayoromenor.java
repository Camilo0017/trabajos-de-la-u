package Logic.trabajoenclase;

import java.util.Scanner;

public class mayoromenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mayor = 0, menor = 0, fuerarango = 0;
        System.out.println("Ingrese la cantidad de personas que va a evaluar: ");
        int n = sc.nextInt();
        int[] edades = new int[n];

        for (int i = 0; i < edades.length; i++) {
            System.out.println("Ingrese las edades a evaluar :");
            edades [i] = sc.nextInt();
        }
        for (int i = 0; i < edades.length; i++) {
            if (edades[i] < 0 || edades[i] > 120) {
                fuerarango++;
            } else if (edades[i] < 18) {
                menor++;
            } else {
                mayor++;
            }
        }
        System.out.println("Las personas mayores son: " + mayor);
        System.out.println("Las personas menores son: " + menor);
        System.out.println("Las personas fuera del rango son: " + fuerarango);
    }
}