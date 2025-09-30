import java.util.List;
import java.util.ArrayList;

public class ListanLajittelu {
    public static void main(String[] args) {
        List<String> kirjaimet = new ArrayList<>();
        kirjaimet.add("b");
        kirjaimet.add("a");
        kirjaimet.add("c");

        kirjaimet.sort(null);

        System.out.println(kirjaimet);


    }
    
}
