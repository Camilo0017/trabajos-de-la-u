import java.util.Scanner;

public class ejercicio {
    public static void main(String[] args) {
        int N1 = 0, N2 = 0, N3 = 0, N4 = 0, N5 = 0, N6 = 0, N7 = 0, N8 = 0, N9 = 0, N10 = 0, resultado = 0;
        Scanner leer = new Scanner(System.in);
        System.out.println("Ingrese N1");
        N1 = leer.nextInt();
        System.out.println("Ingrese N2");
        N2 = leer.nextInt();
        System.out.println("Ingrese N3");
        N3 = leer.nextInt();
        System.out.println("Ingrese N4");
        N4 = leer.nextInt();
        System.out.println("Ingrese N5");
        N5 = leer.nextInt();
        System.out.println("Ingrese N6");
        N6 = leer.nextInt();
        System.out.println("Ingrese N7");
        N7 = leer.nextInt();
        System.out.println("Ingrese N8");
        N8 = leer.nextInt();
        System.out.println("Ingrese N9");
        N9 = leer.nextInt();
        System.out.println("Ingrese N10");
        N10 = leer.nextInt();
        
        resultado = N1+N2+N3+N4+N5+N6+N7+N8+N9+N10;
        System.out.println("El resultado de la suma es " + resultado);
        System.out.println("Y tu número es:");
        if (resultado %2 == 0) {    
            System.out.println("Es Par");
            }
            else {
                System.out.println("Es Impar");
            }
        }
        
    }