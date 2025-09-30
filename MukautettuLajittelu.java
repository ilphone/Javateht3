import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class MukautettuLajittelu {
    public static void main(String[] args) {
        List<String> sanalista = new ArrayList<>();

        sanalista.add("pisimmänsanan");
        sanalista.add("lyhyt");
        sanalista.add("kieroutunut");
        sanalista.add("pidempi");


        sanalista.sort(Comparator.comparingInt(String::length));

        System.out.println(sanalista);
        
        
    }


}
