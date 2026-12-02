// Ejercicio 4: Calcular menor, mayor y promedio.
import java.util.Scanner;

public class arrayprom{
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        System.out.println("--- PROMEDIOS DE ESCUELA ---");
        System.out.println("Ingrese la cuantos niños hay en tu salon: ");
        int b = e.nextInt();
        double suma = 0, prom = 0;
        double[]a= new double[b];
        double mayor = 0, menor = 0;
        for (int i = 0; i<a.length; i++){
            System.out.println("Ingrese la calificacion del niñ@ #"+(i+1)+ " SOLO DE 0-10");
            a[i]=e.nextDouble();
            
            while (a[i]>10 || a[i]<0){
                System.out.println("Error. Solo se pueden cantidades de 0-10. Intentalo de nuevo: ");
                a[i]=e.nextDouble();
            }
            suma = suma + a[i];
            if (i==0){
                mayor = a[0];
                menor = a[0];
            }else{
                if (mayor <a[i]){
                    mayor = a[i];
                }
                if (menor >a[i]){
                    menor = a[i];
                }
            }
            
           
            

        }
        prom = suma / a.length;
        System.out.println("El promedio de las calificaciones del salon fue de: "+prom+" \n La calificacion menor es: "+menor+" \n La calificacion mayor es: "+mayor);
        e.close();
    }
}