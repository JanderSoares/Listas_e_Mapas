import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class exemploHashSet {
    public static void main(String[] args) {
        HashSet<String> moedas=new HashSet<>();
        moedas.add("Real Brasileiro");
        moedas.add("Dolar Americano");
        moedas.add("Real Digital");
        moedas.add("Bitcoin");
        moedas.add("Bitcoin");//Não aceita duplicados

        for(String moeda : moedas){
            System.out.println(moeda);
        }
    }
}
