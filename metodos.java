import java.util.Scanner;

public class metodos {
    public static int [] LLenarArreglo(int n, Scanner sc){
    int [] a = new int[n];
    for (int i = 0; i < n; i++) {
        System.out.println("Ingrese el número " + (i + 1));
        a[i] = sc.nextInt();
    }
    return a;
}
 public static void ImprimirArreglo (int[] a) {
        System.out.println("Ahora vamos a mostrar el arreglo como el profe lo hace");
    for (int i = 0; i < a.length; i++) {
        System.out.print(a[i] + " - ");
    }
 } public static int  PedirCantidad (Scanner sc){
    int n = 0;
     System.out.println("Ingrese la cantidad de personas");
     n = sc.nextInt();
     return n;
 } public static void Divisible (int [] a) {
    for (int i = 0; i < a.length; i++) {
        if (a[i] % 2 == 0) {
            System.out.println("Números divisibles entre 2");
            System.out.print(a[i] + " - ");
        long resultado = (long) a[i] * a[i] * a[i];
        System.out.println(a[i] + " es par, el resultado es: " + resultado);
    } else { 
        System.out.println(a[i] + " es impar.");
    }
 }
}
}