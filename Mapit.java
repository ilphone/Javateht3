import java.util.Map;
import java.util.HashMap;


public class Mapit {
    public static void main(String[] args){
        Map<String,Integer> parit = new HashMap<>();
        Map<Integer, String> toisetParit = new HashMap<>();

        parit.put("A",1);
        parit.put("B",2);

        toisetParit.put(1,"Punainen");
        toisetParit.put(2,"Sininen");

        System.out.println(parit.get("A"));
        for(Map.Entry<String, Integer> entry : parit.entrySet()){
            System.out.println(entry.getKey() + "=" + entry.getValue());

        }

        for(Integer avain : toisetParit.keySet()){
            System.out.print(avain + " ");
        }

    }    
}
