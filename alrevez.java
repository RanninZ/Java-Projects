// Ejercicio 1: Leer 10 numeros e imprimirlos alrevez
import java.util.Scanner;

public class alrevez{
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        int b=10;
        double[] a = new double[b]; 
        for (int i = 0; i<a.length; i++ ){
            System.out.println("Ingresa el #"+(i+1)+" numero");
            a[i] = e.nextDouble();
            
        }
        for (int i =a.length-1; i>=0; i--){
            System.out.print(a[i]+", ");
        }
        e.close();
    }
}