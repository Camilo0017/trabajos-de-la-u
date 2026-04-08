import java.util.Scanner;

public class software {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int[] edades = new int[20];
        int[] semestres = new int[20];
        String[] cargos = new String[20];
        String[] conocimientos = new String[20];
        int seleccionados = 0;
        for (int i = 0; i < 20 && seleccionados < 10; i++) {
            
        }
        while (seleccionados < 10) {
        System.out.println("*NUEVO ASPITANTE");
        
        System.out.println("Edad: ");
        int edad = leer.nextInt();

        System.out.println("Semestre 4 o 5: ");
        int semestre = leer.nextInt();
        leer.nextLine();

        System.out.println("Cargo FRONTED / BACKEND / DBA:" );
        String cargo = leer.nextLine().toLowerCase();

        boolean conocimientoValidos = false;

        if (cargo.equals("FRONTED")) {
            System.out.println("Conocimiento (angular / net / react): ");
            String conocimiento = leer.nextLine().toLowerCase();

            if (conocimiento.equals("angular") ||
               conocimiento.equals("net") ||
               conocimiento.equals("react")) {
               conocimientoValidos = true;
                
                
            }
        }   else if (cargo.equals("BACKEND")) {
            System.out.println("Conocimienyos (nodejs / python / C#): ");
            String conocimiento = leer.nextLine().toLowerCase();

            if (conocimiento.equals("nofrks") ||
               conocimiento.equals("python") ||
               conocimiento.equals("C#")) {
               conocimientoValidos = true;
            }
            else if (cargo.equals("DBA")) {
                conocimientoValidos = true;
        }
        if (edad >= 18 && (semestre == 4 || semestre == 5) && conocimientoValidos) {
            seleccionados++;
            System.out.println("ACEPTADO (seleccionado #" + seleccionados + ")");
        } else {
            System.out.println("No CUMPLE los requisitos");
        }
    }
    System.out.println("Seleccionados los 10 practicantes");
}
}
}



