import java.util.Scanner;

public class holamundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.println("Ingrese la dimensión del arreglo");
        n = sc.nextInt();
        int[] a = new int[n];
        a = LlenarArreglo(a);
        Mostrar(a);
        }
    public static int [] LlenarArreglo(int[] a) {
    for (int i = 0; i < a.length; i++) {
            a[i] = (int) (Math.random() * 200 + 1);
        }
        return a;
}
    public static void Mostrar (int [] a){
        for (int i = 0; i < a.length; i++) {
            System.out.println(" - " + a[i]);
        }
    }
}