import java.util.Arrays;
import java.util.Scanner;

public class posicion {
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        System.out.println("--- INVENTARIO ---");
        int[] a = {92, 100, 300, 200, 100};
        System.out.print("[");
        for (int i = 0; i<a.length; i++){
            System.out.print("$"+a[i]);
            if (i<a.length-1){
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("Ingresa el espacio del inventario que quieres cambiar: ");
        int p = e.nextInt();
        System.out.println("Ingresa el precio nuevo: $");
        int valor = e.nextInt();
        a[p-1] = valor;
        System.out.println("La lista queda nueva queda asi: "+Arrays.toString(a));

        e.close();
    }
}
