import java.util.Scanner;

public class edades {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int ed1 = 0, ed2 = 0, ed3 = 0, ed4 = 0, ed5 = 0, resultado = 0;
        System.out.println("Ingrese edad 1");
        ed1= leer.nextInt();
        System.out.println("Ingrese edad 2");
        ed2= leer.nextInt();
        System.out.println("Ingrese edad 3");
        ed3= leer.nextInt();
        System.out.println("Ingrese edad 4");
        ed4= leer.nextInt();
        System.out.println("Ingrese edad 5");
        ed5= leer.nextInt();

        resultado=(ed1+ed2+ed3+ed4+ed5)/5;
        System.out.println("El promedio de las 5 edades es " + resultado);
        System.out.println("Vamos a determinar en que categoria de edades están ");

        if (resultado < 11) {
            System.out.println("El promedio está en niños");
        }
        else if (resultado > 11 && resultado < 18) {
            System.out.println("El promedio está en adolecentes");
        }
        else if (resultado > 11 && resultado < 18) {
            System.out.println("El promedio está en adolecentes");
        }
        else if (resultado > 17 && resultado < 26) {
            System.out.println("El promedio está en joven adulto");
        }
        else if (resultado > 25 && resultado < 31) {
            System.out.println("El promedio está en Adulto");
        }
        else if (resultado > 31 && resultado < 50) {
            System.out.println("El promedio está en Adulto Mayor");
        }
        else if (resultado > 50) {
            System.out.println("El promedio está en Vejez");
    
}

    }
}