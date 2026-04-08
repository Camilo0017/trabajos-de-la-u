import java.util.Scanner;

public class potencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.println("Cuántos números vas a evaluar ");
        n = sc.nextInt();

        int[] a = new int[n];
        int[] Result = new int[n];
        // .. LLENAMOS EL ARREGLO
        a = LlenarArreglo(a);
        MostrarArreglos(a);
        System.out.println();
        Result = arregloPotencia(a);
        System.out.println("Vamos a mostrar el resultado ");
        MostrarArreglos(Result);
    }

    public static int[] LlenarArreglo(int[] a) {
        for (int posicion = 0; posicion < a.length; posicion++) {
            a[posicion] = (int) (Math.random() * 10 + 1);
        }
        return a;
    }

    public static void MostrarArreglos(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.println(" " + a[i]);

        }
    }

    public static int[] arregloPotencia(int[] a) {
        int[] Result = new int[a.length];
        for (int i = 0; i < Result.length; i++) {
            if (a[i] % 2 == 0) {
                Result[i] = (int) Math.pow(a[i], 3);
            } else {
                Result[i] = (int) Math.pow(a[i], 4);
            }
        }
        return Result;
    }

}
