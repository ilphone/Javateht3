import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;


public class Opiskelijalista {
    public static void main(String[] args){
        Scanner luku = new Scanner(System.in);
        List<String> opiskelijat = new ArrayList<>();
        System.out.println("Anna opiskelijoiden nimiä: (stop lopettaaksesi)");
        
        while(true){
            String nimi = luku.nextLine();
            if(nimi.equalsIgnoreCase("stop")){
                break;
            }
            opiskelijat.add(nimi);
        }
        luku.close();
        for(String opiskelija : opiskelijat){
            System.out.println(opiskelija);
        }
        

    }
}
