import java.util.Scanner;

public class contar {
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        System.out.println("Ingresa cuantos datos vas a escribir: ");
        int b = e.nextInt();
        int suma = 0;
        int []a = new int[b];
        for (int i = 0; i<a.length; i++){
            System.out.println("Ingresa el #"+(i+1)+" numero");
            a[i] = e.nextInt();
            boolean esPar = a[i] % 2 == 0.0;
            if (esPar){
                suma++;
            }

        }
        System.out.print("La cantidad de numeros pares es de: "+suma);
        e.close();
    }
}
