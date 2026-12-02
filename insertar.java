import java.util.Arrays;

public class insertar {
    public static void main(String[] args){
        int []a={4, 8, 2, 9, 6};
        int p = 2, as= 0;
        int valor = 7, suma = 1;
        String c = "", res= "", ins="";
        for (int i = a.length - 1; i>p; i--){ // a.length = 5, se lee con menos 1 porque empieza desde el 0, y "i" va a ir de decremento "--"
            if (i>p){
                res = "Si";
                a[i] = a[i-1]; // Primera vuelta, a (4) es igual a [4-1] por lo tanto a en la posicion 4 es igual a a en la posicion 3
                as = i-1;
                ins = "a["+i+"]"+" = a["+as+"]";
            }
            c = "Paso: "+ suma + " i: "+ i+ " i>p: "+ res+ " Instruccion: "+ ins + "Arreglo a: "+Arrays.toString(a);
            System.out.println(c);
            suma++;
        }
        res = "No";
        a[p] = valor; 
        System.out.println("Paso: "+ suma + " i: "+ 2+ " i>p: "+ res+ " Instruccion: a[2] = valor"+ "Arreglo a: "+Arrays.toString(a));
    }
}
