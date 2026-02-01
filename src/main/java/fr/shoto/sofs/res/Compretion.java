package fr.shoto.sofs.res;

import fr.shoto.sofs.entity.BlockS;
import fr.shoto.sofs.entity.Structuration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Compretion {
    /**
     * @Class Sert à enlever les récurrences/répétition/taille des données avant de les envoyer dans une request
     */
    Structuration structuration;
    Map<String, Object> map;


    public Compretion(Structuration structuration) {
        this.structuration = structuration;
        this.map=new HashMap<>();
    }

    /**
     *
     * @return Juste les coordonnées des block de la structure
     */
    public List zone(){
        List res=new ArrayList<>();
        for(BlockS s:  this.structuration.getBlockList()) {
            List req=new ArrayList<>();
            req.add(s.getX());
            req.add(s.getY());
            req.add(s.getZ());
            res.add(req);
        }
            return res;
    }

    /**
     *
     * @return Récupère et retourne une version non-récursive des Méta-data des blocks
     */
    public  List onRecupData2(){
        List res= new ArrayList<>();
        for (BlockS s:this.structuration.getBlockList()) {
            if(!s.getData().trim().isEmpty()) {
                System.out.println(s.getData() + "intrested : "+s.getTxu());
                res.add((long) Integer.parseInt(s.getData()));
            }
        }
        if (res.isEmpty()) {
            res.add("no data in");
            return res;
        }
        return compact(res);
    }

    /**
     *
     * @return Version non-récursive des textures (quelle texture est appliquée à quelle block)
     */
    public List<String> ComptactTexture(){
        System.out.println("txt on init");
        List<Long> dtx=new ArrayList<>();
        this.structuration.getBlockList().forEach((e)->{
            dtx.add( (long) e.getTxu());//do in
        });
return compact(dtx);
    }

    /**
     *
     * @param dtx Liste dont on veut supprimer la récursivité
     * @return Liste compact
     */
    public List compact(List<Long> dtx){
        List res=new ArrayList<String>();
        Long before=dtx.get(0);
        res.add("0:"+before);
        Long lenth=0l;
        for (Long e:dtx) {//todo that in do
            if(e != before){
                res.add(lenth+":"+e);
                lenth=0l;
            }
            lenth++;
            before=e;
        }
        return res;
    }

}
