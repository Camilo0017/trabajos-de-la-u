package taller;

import java.util.Scanner;

public class primerejer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.println("¿Cuántos números vas a ingresar?");
        n = sc.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingresa el número " + (i + 1) + ": ");
            numeros[i]= sc.nextInt();
        }
    int max = numeros[0];
    int min = numeros[0];

    for (int i = 1; i < numeros.length; i++) {
        if (numeros[i] > max) {
            max = numeros[i];
        } else if (numeros[i] < min) {
            min = numeros[i];
        }
    }
    System.out.println("Valor Máximo: " + max);
    System.out.println("Valor Mínimo: " + min);
    }
}
