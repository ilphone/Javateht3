import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class Laskuri {
    public static void main(String[] args) {
        Scanner luku = new Scanner(System.in);
        Map<String, Integer> sanat = new HashMap<>();

        String lause = luku.nextLine();
        String[] splitSanat = lause.split("\\s+");

        for(String sana : splitSanat){
            sanat.put(sana.trim().toLowerCase(), sanat.getOrDefault(sana.trim().toLowerCase(), 0) + 1);
        }

        System.out.println(sanat);
        luku.close();
    }
    
}
