import java.util.Scanner;

public class notafinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nota");
        int nota = sc.nextInt();
        sc.nextLine();

        if (nota >= 30) {
            System.out.println("Aprobó");
        } else {
            System.out.println("no aprobó");

        System.out.println("¿Reprobo una materia?");
        String materia = sc.nextLine();

        if (materia.equalsIgnoreCase("Si")) {
            System.out.println("Puede recuperar");
        }else {
            System.out.println("No tienes habilitado la recuperación");
        }
        }
    }
}
