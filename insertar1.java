public class insertar1 {
    public static void main(String[] args) {
        int[] a = {4, 8, 2, 9, 6};
        int p = 2, as = 0;
        int valor = 7, suma = 1;
        String res = "", ins = "", arr = "";

        // Arreglo inicial
        arr = "[";
        for (int k = 0; k < a.length; k++) {
            arr += a[k];
            if (k < a.length - 1) arr += ", ";
        }
        arr += "]";
        System.out.println("Arreglo inicial: " + arr);
        System.out.println();

        // Encabezado de la tabla
        System.out.printf("%-6s | %-3s | %-5s | %-18s | %s%n",
                "Paso", "i", "i>p", "Instruccion", "Arreglo");
        System.out.println("-------+-----+-------+--------------------+----------------------");

        for (int i = a.length - 1; i > p; i--) {
            if (i > p) {
                res = "Si";
                a[i] = a[i - 1];
                as = i - 1;
                ins = "a[" + i + "] = a[" + as + "]";
            } else {
                res = "No";
            }

            // Arreglo después de esta vuelta
            arr = "[";
            for (int k = 0; k < a.length; k++) {
                arr += a[k];
                if (k < a.length - 1) arr += ", ";
            }
            arr += "]";

            System.out.printf("%-6d | %-3d | %-5s | %-18s | %s%n",
                    suma, i, res, ins, arr);
            suma++;
        }

        // Última comparación: i = p, la condición es falsa y sale del ciclo
        res = "No";
        arr = "[";
        for (int k = 0; k < a.length; k++) {
            arr += a[k];
            if (k < a.length - 1) arr += ", ";
        }
        arr += "]";
        System.out.printf("%-6d | %-3d | %-5s | %-18s | %s%n",
                suma, p, res, "No sale", arr);

        // Se inserta el valor
        a[p] = valor;
        arr = "[";
        for (int k = 0; k < a.length; k++) {
            arr += a[k];
            if (k < a.length - 1) arr += ", ";
        }
        arr += "]";
        System.out.println();
        System.out.println("Se inserta el valor " + valor + " en a[" + p + "]");
        System.out.println("Arreglo final: " + arr);
    }
}
