import fr.shoto.sofs.entity.BlockS;
import fr.shoto.sofs.entity.Structuration;
import fr.shoto.sofs.res.Compretion;

public class ComprestionTest {
    public static void main(String[] args) {
        Structuration s= new Structuration("jouer1","test01Comps");
        //s.getBlockList().add(new BlockS(1,1,0,0));
        float i =-15;
        int i2=16;
        try {
            ;


            for (int x = 0; x < i2; x++){
                s.getBlockList().add(new BlockS(x,2,0,1));
              //  // System.out.println(x+" : X + Y :"+y);

            }
            System.out.println("it inside: "+s.getBlockList().size()+"blocks");
            Compretion comp = new Compretion(s);
            System.out.println(comp.ComptactTexture());
            i=1;
            System.out.println(i+" : nb elem");
            System.out.println("rendement: "+(s.getBlockList().size()/1-i)+"%");
        }catch (Exception e){
            System.err.println(e.getMessage());
        }
    }

}

/**
 *       for (int x = -2; x > i2; x--){
 *                     s.getBlockList().add(new BlockS(x,0,0,1));
 *                    // System.out.println(x+" : X + Y :"+y);
 *                     if(x==-10 ) s.getBlockList().add(new BlockS(11,112,0,1));
 *                 }
 */