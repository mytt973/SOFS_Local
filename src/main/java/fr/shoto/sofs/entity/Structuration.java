package fr.shoto.sofs.entity;

import org.bukkit.block.Block;
import java.util.ArrayList;
import java.util.List;


public class Structuration {

    private String named;
    private String UIName;

    private BlockS blockSI;
    private List<BlockS> blockList;
    private ArrayList<String> dataTxt = new ArrayList<>();

    public void reInit(String UIName) {
        this.named = "default";
        this.UIName = UIName;
        this.blockList = new ArrayList<>();
        this.dataTxt = new ArrayList<>();
    }

    public Structuration(String UIName) {
        reInit(UIName);
    }

    /**
     *
     * @class est le tableau de block qui contient toutes les informations d'une structure
     */

    public Structuration(String pl, String n) {
        reInit(pl);
        this.named = n;
    }

    /**
     * @description Ajoute un block à this structure, si c'est le 1er block s'initialise et tout les
     * autres block seront comparer à lui d'un point de vue géographique
     * @param block Block à ajouter
     */
    public void addOne(Block block) {
        if (blockSI == null) {
            System.out.println("initialisation de la structure");
            blockSI = new BlockS(block.getX() - 1, block.getY() - 1, block.getZ() - 1, -1);
        }
        List<String> arrayL=cleanTexture(block.getBlockData().toString());
       // System.out.println(arrayL);
        int txu=postTexture(arrayL.get(0).toString());
        BlockS blockS=new BlockS(
                block.getX() - blockSI.getX(),
                block.getY() - blockSI.getY(),
                block.getZ() - blockSI.getZ(),
                txu);
        if(arrayL.size()==2){
            if(sameVersion(dataTxt.get(txu))){
               // System.out.println("is in : "+dataTxt.get(txu));
                 blockS.changeData(toDataNb(arrayL.get(1)));}
        }
        this.blockList.add(blockS);
    }

    /**
     * @description Liste les types de block au quelle on veut enregistrer ces méta-data
     * @param world type de block en entrée
     * @return True si le block est dans la liste L
     */
    public  boolean sameVersion(String world){
        List<String> l = new ArrayList<>();
        l.add("_slab");l.add("_stairs");
        l.add("iron_bars");l.add("_button");

        for (String u:l) {
            if(world.contains(u)){return true;
            }
        }
        return false;
    }

    /**
     *
     * @param blockData Liste des méta-data d'un block
     * @return une chaine de nombre équivalente au méta-data ( [facing=west,north=true] => "24" )
     */
    private String toDataNb(String blockData){
//        compData=[02, 04, 026, 02, 52, 004, 0003, 02, 02, 04, 54, 036, 03, 054],
        //todo commence par 0 et n'à pas de 1 // pk pas ping 55,5,... simple et unique 555 n existe pas
        //stringt , open, sens , oriente
        String res="";



        if (blockData.contains("hinge")){
            res+=(blockData.contains("hinge=left"))?"5":"9";
        }

        if(blockData.contains("east=")){
        if(blockData.contains("east=true"))
            res+=1;

        if(blockData.contains("north=true"))
            res+=2;
        if(blockData.contains("south=true"))
            res+=3;
        if(blockData.contains("west=true"))
            res+=4;
        return res;
        }



        if (blockData.contains("type")){
            res+=(blockData.contains("type=top"))?"1":"2";
            res+=(blockData.contains("type=double"))?"5":"";

        }
        if (blockData.contains("half")){
            res+=(blockData.contains("half=top"))?"5":"";
            res+=(blockData.contains("half=upper"))?"5":"";

        }

        if (blockData.contains("open")){
            res+=(blockData.contains("open=true"))?"8":"";
        }

        String[] op= blockData.split(",");
            for (String p:op) {
                if(p.contains("powered")) continue;



                if(p.contains("shape")){
                    switch (p) {
                        case "shape:straight":
                            res += 1;
                            break;
                        case "shape=inner_left":
                            res += 2;
                            break;
                        case "shape=inner_right":
                            res += 3;
                            break;
                        case "shape=outer_left":
                            res += 4;
                            break;
                        case "shape=outer_right":
                            res += 6;
                            break;
                    }
                }

                if (p.contains("facing")){
                    switch (p) {
                        case "facing=north":
                            res+=1;
                            break;
                        case "facing=south":
                            res+=2;
                            break;
                        case "facing=east":
                            res+=3;
                            break;
                        case "facing=west":
                            res+=4;
                            break;
                    }
                }

            }


      //  System.out.println(res);
        return res;}

    /**
     * @description Verifier si dataTxt contiens cette texture, s'il ne trouve rien l'ajoute à dataTxt
     * @param block
     * @return L'indexe de la texture dans dataTxt
     */
    private int postTexture(String block) {
        if (!dataTxt.contains(block)) dataTxt.add(block);
        return dataTxt.indexOf(block);
    }

    /**
     *  Supprime un block de la liste
     * @param block
     */
    public void removeOne(Block block) {
        BlockS rev = null;
        BlockS blc = new BlockS(
                block.getX() - blockSI.getX()
                , block.getY() - blockSI.getY()
                , block.getZ() - blockSI.getZ()
                , 0
        );


        for (BlockS s : this.getBlockList()) {
            boolean bool = s.getX() == blc.getX() &&
                    s.getY() == blc.getY() &&
                    s.getZ() == blc.getZ();
            if (bool) {
                rev = s;
                break;
            }
        }

        if (rev != null)
            this.blockList.remove(rev);

    }


    public String getNamed() {
        return named;
    }

    public String getUIName() {
        return UIName;
    }

    public List<BlockS> getBlockList() {
        return blockList;
    }

    public ArrayList<String> getDataTxt() {
        return dataTxt;
    }

  /*  public void checkInEnd() {
        this.blockList.forEach(blo -> {

            if (blo.equals(blo)) {
                return;
            }
        });
    }
*/

    /**
     * Sert à séparer les données brutes d'un block en donnée compatible à l'appli afin de minimiser leur quantité
     * @param postText Les méta-data d'un block minecraft en String  ( CraftBlockData{minecraft:crafttable[facing=west]} )
     * @return Un tableau de 2 elements avec le type du block et puis ces data, ( [crafttable,[facing=west]] )
     */
    public  List<String> cleanTexture(String postText) {
        List<String> res=new ArrayList<>();
     //   System.out.println(postText+" is postText");
        postText = postText.replace("CraftBlockData{minecraft:", "");
        postText = postText.replace("}", "");
     //   System.out.println(postText + ": c");todo change by object how can return somme num like 1324! ?

        if (postText.contains("[")) {
            postText = postText.replace("[", ":4pm");
            String[] reWork = postText.split(":4pm");
            postText = reWork[0];

            String compo = reWork[1];
            if (compo.contains("waterlogged")) {
                compo = compo.split(",waterlogged")[0] + "]";//todo not alwas on and, and auther typeoff
            }
            compo = compo.replace("]", "").toString();
            res.add(postText.toString());
            res.add(compo);
            return  res;
        }
        else res.add(postText);
return res;
    }


    @Override
    public String toString() {
String str="";
        for (BlockS s: getBlockList()) {
            str+=s.toString()+" \n ";
        }



        return "Structuration{" +
                "named='" + named + '\'' +
                ", UIName='" + UIName + '\'' +
                ", blockList='" + str + '\'' +
                '}';
    }
}
