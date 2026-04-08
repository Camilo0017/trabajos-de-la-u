import java.util.Scanner;

public class metodo {
    public static Double SumarTresNumeros (Double n1,Double n2, Double n3)
    {
        
        Double result=0.0;
        result=n1+n2+n3;
        return result;
    }
    public void PediNumeros(){
   
    Double numerito1=0.0, aquel=0.0, resultado=0.0, total=0.0;
    Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el Numero 1");
        numerito1 = sc.nextDouble();
        System.out.println("Ingrese el Numero 2");
        aquel = sc.nextDouble();
        System.out.println("Ingrese el Numero 3");
        resultado = sc.nextDouble();
        total = SumarTresNumeros(aquel, resultado, numerito1);
        System.out.println("La suma de los 3 numeros es: " + total);
    } 
}

    