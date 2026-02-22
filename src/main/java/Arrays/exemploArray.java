package Arrays;

public class exemploArray {
    public static void main(String[] args) {
        double[] notas=new double[4];
        notas[0]=4.5;
        notas[1]=5.0;
        notas[2]=6.7;
        notas[3]=7.0;
        for(int i=0;i<4;i++){
            System.out.println("Nota "+(i+1)+": "+notas[i]);
        }
    }
}
