/*Prolema: Simuar una sala de cine pequeña de 4 filas por 5 columnawas.
Los asientos libres se representan con 'L' y los ocupados con 'O'. 
El programa muestra la salam, permite al usuario elegir una fila y 
una columna para reservar su boleto, valida si el asiento disponible 
y actualiza el mapa */

import java.util.Scanner;

public class ReservaCineDesdeMatriz {
    public static void main(String[] args){
        Scanner e = new Scanner(System.in);
        char[][]sala = {
            {'L', 'L', 'O', 'L', 'L'},
            {'L', 'O', 'O', 'L', 'L'},
            {'L', 'L', 'L', 'L', 'L'},
            {'O', 'O', 'L', 'O', 'L'}
        };
        int o = 0;
        do{
            System.out.println("--- REGISTRO DE SALA DE CINE ---");
            System.out.println("(L=Libre, O = Ocupado, R = Reservado)");
            System.out.println("    Col 0 Col 1 Col 2 Col 3 Col4");
            for (int i = 0; i<sala.length; i++){
                System.out.print("F"+i+"    ");
                for (int j = 0; j<sala[i].length; j++){
                    System.out.print("["+sala[i][j]+"]  ");

                }
                System.out.println();

            }
            System.out.println("¿Desea registrar otra fila?: [1] Si [2] No");
            o = e.nextInt();
            while (o!=1 && o!=2){
                System.out.println("ERROR.\n Ingresa una cantidad valida:");
                o = e.nextInt();
            }
            if(o==1){
                System.out.println("Ingresa una fila (0-4)");
                int a = e.nextInt();
                System.out.println("Ingresa una columna (0-3)");
                int c = e.nextInt();

                while (a<0||a>4 && c<0||c>3){
                    System.out.println("ERROR. \n No existen esas columnas o filas");
                    System.out.println("Ingresa una fila (0-4)");
                    a = e.nextInt();
                    System.out.println("Ingresa una columna (0-3)");
                    c = e.nextInt();
                }
                if (sala[a][c]=='L'){
                    sala[a][c] = 'R';
                    System.out.println("Su asiento fue reservado con exito!");
                    for (int i = 0; i<sala.length; i++){
                        for (int j = 0; j<sala[i].length; j++){
                            System.out.print(sala[i][j]+"");

                        }
                        System.out.println();
                    }
                } else if (sala[a][c]=='O'){
                    System.out.println("Asiento ocupado");
                }else if (sala[a][c]=='R'){
                    System.out.println("Ya reservaste el lugar");
                }
            
            }
            if (o==2){
                System.out.println("Hasta luego!");
            }
            
        }while (o!=2);
        
        
        e.close();
        
    }
}
