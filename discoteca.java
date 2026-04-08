import java.util.Scanner;

public class discoteca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su edad para verificar el ingreso");
        int edad = sc.nextInt();
        sc.nextLine();

        if (edad >=18) {
            System.out.println("Acceso permitido");
        } else {
            System.out.println("Acceso negado");
        
        System.out.println("¿Viene acompañado?");
        String acompanado = sc.nextLine();   

        System.out.println("¿El evento permite menores?");
        String menores = sc.nextLine();
        
        if (acompanado.equalsIgnoreCase("si") && menores.equalsIgnoreCase("si")) {
            System.out.println("Permitido");
        }
        else {
            System.out.println("Suerte para la próxima");
        }
    }
}
}