import fr.shoto.sofs.res.Request;

import java.util.ArrayList;
import java.util.List;


public class MdpTest {




        public static void main(String[] args) {
            int length = 12; // Longueur du mot de passe
            //System.out.println(Request.generatePassword(length));
String world="irons_stairs";





            if(sameVersion2(world)){
            System.out.println("is in !");}
            else
            {
                System.out.println("is not in");
            }

        }


    public static boolean sameVersion2(String world){
        List<String> l = new ArrayList<>();
        l.add("_slab");l.add("_stairs");l.add("iron_bars");l.add("_button");

        for (String u:l) {
            if(world.contains(u)){return true;
            }
        }
        return false;
    }





    public static boolean sameVersion(String world){
            List<String> l = new ArrayList<>();
            l.add("_slab");l.add("door");l.add("_stairs");l.add("_pane");
            String phrase=" end_rod iron_bars wall_torch";
            for (String u:l) {
                if(world.contains(u)){return true;
                }
            }
            return phrase.contains(world);
        }


    }

