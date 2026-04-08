package taller;

import java.util.Scanner;

public class segundoejer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.println("Ingrese la cantidad de números que desea evaluar: ");
        n = sc.nextInt();

        int[] numeros = new int[n];

        System.out.println("Array Ordenado");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingresa el número: " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }
        ordenarAscendente(numeros);
        System.out.println("Números ordenados ascendentemente");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] + " ");
        }
    } public static void ordenarAscendente(int[] numeros) {
        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1; j++) {
                if (numeros[i] > numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }
            }
        }
    }
}
