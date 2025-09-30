import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class Puhelinluettelo {
    public static void main(String[] args) {
        Map<String, String> puhMap = new HashMap<>();        
        Scanner nimi = new Scanner(System.in);
        puhMap.put("Ilari", "04012345678");
        puhMap.put("Pekka","04087654321");
        puhMap.put("Miro","04054321876");

        System.out.print("Kenen numeron haluat: ");
        String hakuNimi = nimi.nextLine();

        System.out.println(puhMap.containsKey(hakuNimi) ? puhMap.get(hakuNimi) : "Ei löydy");
        
        nimi.close();
    
    
    }

}