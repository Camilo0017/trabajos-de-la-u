import java.util.Scanner;

public class arryas {
 
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    metodos m = new metodos();
    int n = m.PedirCantidad(sc);
    int [] a = m.LLenarArreglo(n, sc);
    m.ImprimirArreglo(a);
    m.Divisible(a);
} 

}