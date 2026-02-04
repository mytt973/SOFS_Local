package fr.shoto.sofs.entity;

import fr.shoto.sofs.res.Create;
import org.bukkit.entity.Player;
import java.util.*;

public class PlayerS implements IPlayerS{
    private Player player;
    private Structuration on;
    private boolean toSend;
    private ArrayList<String> initList;

    /**
     * @class : C'est le gestionnaire des Structures pour un joueur
     */
    public PlayerS(Player player)  {
        this.player = player;
        toSend=false;
        on=new Structuration(player.getName());
        this.initList= new ArrayList<>();

    }

    /**
     * Active une structure et désactive celle en cour
     * @param named nom de la structure
     */
    @Override
    public void active(String named) {
        if (!on.getBlockList().isEmpty()){
            desactive();
        }
        if (initList.contains(named)){
            //todo rapatrier au lieux get le struct
            //on = getstrcutExist
        }
        on=new Structuration(player.getName(), named);
        toSend=true;
    }

    /**
     * @description Utilisé afin que le joueur n'est plus de structure actuellement active
     */
    @Override
    public void desactive() {
            if (toSend) {
                save();
            }
            on.reInit(player.getName());
            player.sendMessage(on.getNamed() + " : est désormais desactiver");

    }

    /**
     * @description Supprime la structure actuelle
     */
    @Override
    public void destroy() {
        if (initList.contains(on.getNamed())){
            //requestRemove
        }
        on.reInit(player.getName());
    }

    /**
     *
     * @return la structure actuelle
     */
    @Override
    public Structuration getOn() throws Exception{
        if (on==null)
            throw  new Exception("erreur  la structure est null");
        return on;
    }

    /**
     * @description Sert envoyer la structure actuelle au serveur backend
     */
    @Override
    public void save() {
        if ( on.getBlockList().isEmpty()){
            player.sendMessage("le model est vide");
            return;
        }
        System.out.println(new Create().createCompactStruct(on));

       // if (initList.contains(on.getNamed())){//todo update
player.sendMessage("le model est bien sauvegarder");toSend=false;
    }

    @Override
    public String toString() {


        return "PlayerS{" +
                "player=" + player.getName() +
                ", on=" + on +
                ", size=" + on.getBlockList().size() +
                '}';
    }
}
