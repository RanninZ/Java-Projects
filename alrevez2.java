import java.util.Arrays;
import java.util.Scanner;

public class alrevez2 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);
        int b = 10;
        int[] a = new int[b];

        for (int i = 0; i < a.length; i++) {
            System.out.println("Ingresa el dato #" + (i + 1));
            a[i] = e.nextInt();
        }

        for (int i = 0; i < a.length / 2; i++) {
            int inv = a[i];
            a[i] = a[a.length - 1 - i];
            a[a.length - 1 - i] = inv;
        }

        System.out.println(Arrays.toString(a));
        e.close();
    }
}

