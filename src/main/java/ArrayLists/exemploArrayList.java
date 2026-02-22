package ArrayLists;

import java.util.ArrayList;
import java.util.List;

public class exemploArrayList {
    public static void main(String[] args) {
        List<Double> notas=new ArrayList<>();
        notas.add(4.5);
        notas.add(7.8);
        notas.add(9.3);
        notas.add(6.0);

        //notas.remove(7.8);
        //notas.remove(1);
        System.out.println(notas.size());
        for(int i=0;i<notas.size();i++){
            System.out.println("Nota "+(i+1)+": "+notas.get(i));
        }

        for(Double nota:notas){
            System.out.println(nota);
        }
    }
}
