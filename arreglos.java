import java.util.Scanner;

public class arreglos {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = 0;

    System.out.println("Ingrese la cantidad de personas");
    n = sc.nextInt();

    int [] a = new int[n];
    System.out.println("ingrese número ");
    a[0] = sc.nextInt();
    System.out.println("ingrese número ");
    a[1] = sc.nextInt();
    System.out.println("ingrese número ");
    a[2] = sc.nextInt();
    System.out.println("ingrese número ");
    a[3] = sc.nextInt();
    System.out.println("ingrese número ");
    a[4] = sc.nextInt();

    System.out.println(a[0]);
    System.out.println(a[1]);
    System.out.println(a[2]);
    System.out.println(a[3]);
    System.out.println(a[4]);


    }
}
