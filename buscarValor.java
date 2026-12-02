import java.util.Scanner;

public class buscarValor {
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        System.out.println("Ingresa la cantidad de datos que desea: ");
        int b = e.nextInt();
        int[]a= new int[b]; 
        for (int i= 0; i<a.length; i++){
            System.out.println("Ingresa la cantidad #"+(i+1));
            a[i] = e.nextInt();
        }
        System.out.println("Cual numero quieres buscar: ");
        int c = e.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < a.length; i++){
            if (c==a[i]){
            System.out.println("El numero "+c+" esta en la posicion: "+(i+1));
            }
            encontrado = true;
        }
        if (!encontrado){
            System.out.print("El numero no fue encontrado");
        }
        e.close();
    }
        
}
