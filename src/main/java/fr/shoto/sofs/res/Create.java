package fr.shoto.sofs.res;

import fr.shoto.sofs.entity.Structuration;
import java.util.*;

public class Create {

    /**
     * Crée un utilisateur
     * @param uui nom du joueur
     * @param kke Mot de passe du joueur
     * @return La response de la request
     */
    public  String  createUser (String uui,String kke){

         // todo if non nul/unique
         HashMap<String, Object> data = new HashMap<>();
         String n="name";
         String h="hash";
         data.put(n, uui);
         data.put(h,kke);
        try {
            return Request.post(data,"opi/add");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    /**
     * Version non-compact des Struct
     *
    public  String createStruct(Structuration struct){
        HashMap<String, Object> data = new HashMap<>();
        data.put("player", struct.getUIName());
        data.put("named", "abc"+struct.getNamed());
        data.put("dtxt", struct.getDataTxt());
        data.put("blst", struct.getBlockList() );
        try {
            return Request.post(data,"opi/struct");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }*/

    /**
     * Ajoute une structure côté backend à un utilisateur.
     *
     * @param struct La structure en question
     * @return La response de la request
     */
    public String createCompactStruct(Structuration struct){
        HashMap<String, Object> data = new HashMap<>();
        Compretion compretion=new Compretion(struct);
        System.out.println("on created");
        data.put("player", struct.getUIName());
        data.put("named", Request.generatePassword(3)+"123"+struct.getNamed());
        data.put("blst", compretion.zone() );
        data.put("compData", compretion.onRecupData2());//todo
        data.put("dtxt", struct.getDataTxt());
        data.put("nb",struct.getBlockList().size());
        data.put("compTxt", compretion.ComptactTexture());

        System.out.println("is create");
        try {
          return   Request.post(data,"opi/struct");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}
