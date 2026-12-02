public class promedio { // Inicio del programa
    public static void main(String[] args){ // Inicio del metodo
        int a[] = {4, 8, 2, 9, 6}; // Declaramos el arreglo con sus variables
        int suma = 0, mayor = a[0]; // Declaramos las variables
        for (int i = 0; i< a.length; i++){ // Ciclo donde creamos una variable i y el ciclo llega hasta que sea mayor que a.length
            suma += a[i]; // Suma: suma mas a en el indice del ciclo
            if (a[i] > mayor) {
                mayor = a[i];
            }
        }
        double prom = (double) suma / a.length;
        System.out.println(prom + " "+ mayor);
    }
}


