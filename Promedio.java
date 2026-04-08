import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double promedio = 0.0, n1=0.0, n2=0.0, n3=0.0, n4=0.0, n5=0.0;
        Double pm1=0.0, pm2=0.0, pm3=0.0, pm4=0.0, pm5=0.0;
        System.out.println("Ingresemeos el promedio de la materia 1");
        System.out.println("Ingrese Nota 1");
        n1= sc.nextDouble();
        System.out.println("Ingrese Nota 2");
        n2= sc.nextDouble();
        System.out.println("Ingrese Nota 3");
        n3= sc.nextDouble();
        System.out.println("Ingrese Nota 4");
        n4= sc.nextDouble();
        System.out.println("Ingrese Nota 5");
        n5= sc.nextDouble();
        pm1 = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println("Ingresemeos el promedio de la materia 2");
        System.out.println("Ingrese Nota 1");
        n1= sc.nextDouble();
        System.out.println("Ingrese Nota 2");
        n2= sc.nextDouble();
        System.out.println("Ingrese Nota 3");
        n3= sc.nextDouble();
        System.out.println("Ingrese Nota 4");
        n4= sc.nextDouble();
        System.out.println("Ingrese Nota 5");
        n5= sc.nextDouble();
        pm2 = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println("Ingresemeos el promedio de la materia 3");
        System.out.println("Ingrese Nota 1");
        n1= sc.nextDouble();
        System.out.println("Ingrese Nota 2");
        n2= sc.nextDouble();
        System.out.println("Ingrese Nota 3");
        n3= sc.nextDouble();
        System.out.println("Ingrese Nota 4");
        n4= sc.nextDouble();
        System.out.println("Ingrese Nota 5");
        n5= sc.nextDouble();
        pm3 = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println("Ingresemeos el promedio de la materia 4");
        System.out.println("Ingrese Nota 1");
        n1= sc.nextDouble();
        System.out.println("Ingrese Nota 2");
        n2= sc.nextDouble();
        System.out.println("Ingrese Nota 3");
        n3= sc.nextDouble();
        System.out.println("Ingrese Nota 4");
        n4= sc.nextDouble();
        System.out.println("Ingrese Nota 5");
        n5= sc.nextDouble();
        pm4 = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println("Ingresemeos el promedio de la materia 5");
        System.out.println("Ingrese Nota 1");
        n1= sc.nextDouble();
        System.out.println("Ingrese Nota 2");
        n2= sc.nextDouble();
        System.out.println("Ingrese Nota 3");
        n3= sc.nextDouble();
        System.out.println("Ingrese Nota 4");
        n4= sc.nextDouble();
        System.out.println("Ingrese Nota 5");
        n5= sc.nextDouble();
        pm5 = (n1 + n2 + n3 + n4 + n5) / 5;
        promedio = (pm1 + pm2 + pm3 + pm4 + pm5)/ 5;
        AsignacionBeca(promedio);
        
}
public static void AsignacionBeca(Double promedio){
if (promedio > 4.5) {
            System.out.println("Tu beca es del 100%");
        }
        else if (promedio > 3.9 && promedio <= 4.5) {
            System.out.println("Tu beca es del 70%");
        } else if (promedio > 3.7 && promedio <= 3.9) {
            System.out.println("Tu beca es del 30%");
        } else {
            System.out.println("Siga intentando");
        }
}
}