import java.util.Scanner;

public class romano {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // declarar variables 
        int numero = 0;
        System.out.println("Por favor seleccione cúal número de la lista quiere validar");
        System.out.println(" 1 \n 2 \n 3 \n 5 \n 10 \n 50 \n 100 \n 1000");
        numero = sc.nextInt();
        switch (numero) {
            case 1:
                System.out.println("I");
                break;
            case 2:
                System.out.println("II");
                break;
             case 3:
                System.out.println("III");
                break;
             case 5:
                System.out.println("V");
             case 10:
                System.out.println("X");
                break;
             case 50:
                System.out.println("L");
                break;
             case 100:
                System.out.println("C");
                break;
             case 1000:
                System.out.println("M");
                break;
            default:
                break;
        }
    }
    
}
