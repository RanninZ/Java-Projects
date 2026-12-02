public class secuencial {
    public static void main(String[] args){
        int a[] = {4, 8, 2, 9, 6};
        int buscado = 9;
        int pos  = -1;
        int suma = 1;
        String c = "";
        String res = "";
        for (int i = 0; i<a.length; i++){
            if (a[i]==buscado){
                pos = i;
                res = "Si";
            }else {
                res = "No";
            }
            c = "Pasos : "+ suma + " i = "+ i+ " a[i]= "+a[i]+" pos= "+ pos+ " a[i]==9: "+ res;
            System.out.println(c);
            suma++;
            
        }

    }
    
} 
