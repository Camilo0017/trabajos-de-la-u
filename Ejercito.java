import java.util.Scanner;

import javax.swing.JOptionPane;

public class Ejercito {
public static void main(String[] args) {
    //...
    try (Scanner sc = new Scanner(System.in)) {
    int edad = 0, estatura = 0, genero = 0, fracturas = 0;
    for (int i = 0; i < 30; i++) {
    System.out.println("Ingrese su edad");
    edad = Integer.parseInt(JOptionPane.showInputDialog("Porfavor ingrese su edad"));
    System.out.println("Ingrese su estatura");
    estatura = sc.nextInt();
    System.out.println("Ingrese su genero: 1 si es:Masculino , o 2 si es: Femenino");
    genero = sc.nextInt();
    System.out.println("Ha tenido fracturas? Ingrese 1: SÍ ó 2: NO");
    fracturas = sc.nextInt();
    if(edad > 17 && estatura > 159 && genero == 1 && fracturas == 2) {
        System.out.println("Amigo, bienvenido al Catatumbo");
    //...
    }
    else {
        System.out.println("El bebé de la mami");
        }
    }
    }
}
    }
    