import java.util.Set;
import java.util.HashSet;
import java.util.Scanner;


public class UniikitSanat {
    
    public static void main(String[] args){
        Scanner sanat = new Scanner(System.in);
        Set<String> sanaLista = new HashSet<>();

        System.out.println("Kirjoita sanoja: (stop lopettaa");

        while(true){
            String sana = sanat.nextLine();

            if(sana.equalsIgnoreCase("stop")){
                break;
            }
            sanaLista.add(sana);

        }

        sanat.close();
        System.out.println("Uniikkeja sanoja: " + sanaLista.size());
    }

}
