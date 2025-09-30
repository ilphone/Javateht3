import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

public class Setit {
    public static void main(String[] args){
        Set<String> taivaankappaleet = new HashSet<>();
        Set<Integer> numerot = new HashSet<>();
        TreeSet<Integer> toisetnumerot = new TreeSet<>();

        taivaankappaleet.add("Aurinko");
        taivaankappaleet.add("Kuu");
        numerot.add(4);
        numerot.add(4);
        toisetnumerot.add(3);
        toisetnumerot.add(1);
        toisetnumerot.add(2);
        
        System.out.println(taivaankappaleet);
        System.out.println(numerot);
        System.out.println(toisetnumerot);

    }
}
