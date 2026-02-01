package fr.shoto.sofs.listener;

import fr.shoto.sofs.SOFS;
import fr.shoto.sofs.entity.BlockS;
import fr.shoto.sofs.entity.PlayerS;
import fr.shoto.sofs.entity.Structuration;
import fr.shoto.sofs.res.Create;
import fr.shoto.sofs.res.Request;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import java.util.HashMap;
import java.util.Map;



public class Getteur implements Listener {
    private Map<String,PlayerS> players;

    private  Structuration global;


    public Map<String, PlayerS> getPlayers() {
        return players;
    }


    public Getteur() {
        this.global=new Structuration("server", "init");
this.players=new HashMap<>();
    }

    /**
     * @param event quand un joueur ce connect au serveur
     */

    @EventHandler
    public void joinPlayer(PlayerJoinEvent event) {
        event.getPlayer().sendMessage( "Salut");
        System.out.println("connction on "+event.getPlayer().getName());
         players.put(event.getPlayer().getName(),new PlayerS(event.getPlayer()));
       try {
        persiste(event.getPlayer());
       }catch (Exception e){
           System.err.println("bad request on join: "+e);
       }
    }

    /**
     * Persiste les données du joueur ou crée un nouvel utilisateur
     */
    private void persiste(Player p){ Create cr=new Create();
        String res= Request.generatePassword(12);
        PersistentDataContainer data= p.getPersistentDataContainer();
        if (data.has(new NamespacedKey(SOFS.getPlugin(),"kke"+p.getName()), PersistentDataType.STRING)) {
            p.sendMessage( data.get(new NamespacedKey(SOFS.getPlugin(), "kke" + p.getName()), PersistentDataType.STRING));
            data.set(new NamespacedKey(SOFS.getPlugin(),"kke"+p.getName()), PersistentDataType.STRING,"zg.5z10");}
         else{
           //cr.createUser(p.getName(),res);
            System.out.println("nouveaux  user ");}
    }

    @EventHandler
    public void placeBlock(BlockPlaceEvent e)  throws Exception {
/*
        if(this.blockTest==null){
            System.out.println("testblock");
            this.blockTest=e.getBlock();
        }*/

        String n = e.getPlayer().getName();
        if (players.get(n).getOn().getNamed()!="default") {
            try {
                //   if(players.get(n).getWhereOn()!=null)

                players.get(n).getOn().addOne(e.getBlock());
               // System.out.println(players.get(n).getOn().getBlockList().size() + ": adding");


            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    @EventHandler
    public void removeBlock(BlockBreakEvent e) throws Exception {
    String n=e.getPlayer().getName();
        if (players.get(n).getOn().getNamed()!="default"){
        try {
                players.get(n).getOn().removeOne(e.getBlock());
        } catch (Exception ex) {
          //  System.out.println(ex);

            //e.getPlayer().sendMessage("repose ce block c pas a toi lol");
         }
            //System.out.println(players.get(n).getOn().getBlockList().size()+": removed");
    }
    }

    /**
     * @description Lance un enregistrement d'une structure
     * @param onOff Vérifie si une structure n'est pas déjà active
     * @param id Nom du joueur
     * @param named Nom de la structure
     */
    public void activate(boolean onOff, String id, String named){
        if(onOff){
            players.get(id).active(named);
            System.out.println(id+ " : "+named);
        }else{
            players.get(id).desactive();
        }
    }

    /**
     * Enregistre une structure
     * @param n Nom du joueur
     */
    public void test(String n)
    {
       try {
          players.get(n).save();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        // /*    Structuration stru= players.get(player).getStructIsOn();
        //            new Create().createStruct(stru);*/
        // player.sendBlockChange(player.getLocation(),this.blockTest.getBlockData());

    }

    /**
     *
     * @param pl Nom du joueur
     * @return Nombre de blocks dans ça liste en cours
     */
    public int getNbBlock(String pl){
        int res=0;
        try {
           res = players.get(pl).getOn().getBlockList().size();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return res;
    }
    @EventHandler
    public void leavePlayer(PlayerQuitEvent e){
        players.get(e.getPlayer().getName()).destroy();
    }

    /**
     * Commande de test pour simuler un grand nombre de blocks
     * @param pl Nom du joueur
     * @param i Nb de blocks à enregistrer
     */
    public void spam(String pl,int i){
        try {
           Structuration s= players.get(pl).getOn();
           s.getBlockList().add(new BlockS(1,1,1,1));
            for (int y = 0; y < i; y++){
        for (int x = 0; x < i; x++){
                    s.getBlockList().add(new BlockS(x,y,y,1));
            }
        }
            System.out.println("it inside: "+s.getBlockList().size()+"blocks");
        }catch (Exception e){
            System.err.println(e.getMessage());
    }
    }



}




