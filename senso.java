import java.util.Scanner;

public class senso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int personas = 0, estrato =0;
        double edades = 0.0;
        System.out.println("Ingrese el número de personas que desea evaluar: ");
        personas = sc.nextInt();

        int estrato1=0, estrato2=0, estrato3=0, estrato4=0, estrato5=0, estrato6=0;
        int sumaE1 = 0, sumaE2 = 0, sumaE3 = 0, sumaE4 = 0, sumaE5 = 0, sumaE6 = 0;
        int contE1 = 0, contE2 = 0, contE3 = 0, contE4 = 0, contE5 = 0, contE6 = 0; 


        for (int i = 0; i < personas; i++) {
            System.out.println("Ingrese la edad de la persona: ");
            edades = sc.nextInt();
            System.out.println("Que estrato es (1 a 6): ");
            int Estrato = sc.nextInt();
         switch (personas) {
            case 1:
                sumaE1 += edades;
                contE1++;
                break;
             case 2:
                sumaE2 += edades;
                contE2++;
                break;
             case 3:
                sumaE3 += edades;
                contE3++;
                break;
             case 4:
                sumaE4 += edades;
                contE4++;
                break;
             case 5:
                sumaE5 += edades;
                contE5++;
                break;
            case 6:
                sumaE6 += edades;
                contE6++;
                break;    
            default:
                System.out.println("Estrato invalido");
        }} 
        if (contE1 != 0) {
            sumaE1 = contE1 /estrato1;
            System.out.println("El promedio de edades del estrato 1 son: "+ sumaE1);
        }
        if (contE2 != 0) {
            sumaE2 = contE2 /estrato2;
            System.out.println("El promedio de edades del estrato 2 son: "+ sumaE2);
        }
        if (contE3 != 0) {
            sumaE3 = contE3 /estrato3;
            System.out.println("El promedio de edades del estrato 3 son: "+ sumaE3);
        }
        if (contE4 != 0) {
            sumaE4 = contE4 /estrato4;
            System.out.println("El promedio de edades del estrato 4 son: "+ sumaE4);
        }
        if (contE5 != 0) {
            sumaE5 = contE5 /estrato5;
            System.out.println("El promedio de edades del estrato 5 son: "+ sumaE5);
        }
        if (contE6 != 0) {
            sumaE6 = contE6 /estrato6;
            System.out.println("El promedio de edades del estrato 6 son: "+ sumaE6);
        }
    }
}