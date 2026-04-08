import java.util.Scanner;

public class divisa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double vd = 0.0, pesos = 0.0;
        System.out.println("Ingrese el valor del Dolar");
        vd = sc.nextDouble();
        System.out.println("Ingrese la cantidad de pesos Colombianos");
        pesos = sc.nextDouble();
        System.out.println("La cantidad de dolares son: " + pesos/vd);
    }
}
