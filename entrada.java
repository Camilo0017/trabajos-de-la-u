import java.util.Scanner;

public class entrada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nombre: ");
        String nombre = sc.nextLine();
        
        System.out.println("Ingrese su edad: ");
        int edad = sc.nextInt();

        System.out.println("¿Qué tipo de entrada tiene? 1) General. 2) Preferencial.    3) VIP.");
        int entrada = sc.nextInt();

        int adulto = 1;
        if (edad >= 0 && edad < 14) {
            System.out.println("¿Viene acompañado de un adulto? 1) Sí.  2) No.");
            adulto = sc.nextInt();
        }
        
        if (edad < 0 || entrada < 1 || entrada > 3 || adulto < 1 || adulto > 2) {
            System.out.println("Datos invalidos");
        } else {
            String nombreEntrada = "";
            if (entrada == 1) {
                nombreEntrada = "General";
            } else if (entrada == 2) {
                nombreEntrada = "Preferencial";
        }   else if (entrada == 3) {
                nombreEntrada = "VIP";
        } boolean puedeEntrar = true;
        if (edad < 14 && adulto == 2) {
            puedeEntrar = false;
        } else if (entrada == 3 && edad < 18) {
            puedeEntrar = false;
        } System.out.println("\nNombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Tipo de entrada: " + nombreEntrada);
        if (puedeEntrar) {
            System.out.println("Resultado: Acceso Permitido");
        } else {
            System.out.println("Resultado: Acceso denegado");
        }
    }
}
}