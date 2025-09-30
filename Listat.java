import java.util.List;
import java.util.ArrayList;

public class Listat {
    public static void main(String[] args){
        List<String> lista = new ArrayList<>();
        List<Integer> numerolista = new ArrayList<>();
        List<String> elaimet = new ArrayList<>();
        List<String> kirjaimet = new ArrayList<>();
        List<String> koko = new ArrayList<>();
        List<Integer> looppi = new ArrayList<>();


        lista.add("omena");
        numerolista.add(10);
        numerolista.add(20);
        elaimet.add("Koira");
        elaimet.add("Kissa");
        kirjaimet.add("A");
        kirjaimet.add("B");
        kirjaimet.add("C");
        kirjaimet.remove("B");
        koko.add("1");
        koko.add("2");
        koko.add("3");
        looppi.add(1);
        looppi.add(2);
        looppi.add(3);
        System.out.println(lista);
        System.out.println(numerolista);
        System.out.println(elaimet.get(0));
        System.out.println(kirjaimet);
        System.out.println(koko.size());


        for(int i = 0; i < looppi.size(); i++){
            System.out.println(looppi.get(i));
        }

        for(int i : looppi){
            System.out.println(i);
        }
    }
}