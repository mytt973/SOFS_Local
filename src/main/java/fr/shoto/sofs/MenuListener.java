package fr.shoto.sofs;

import fr.shoto.sofs.entity.PlayerS;
import fr.shoto.sofs.entity.Structuration;
import fr.shoto.sofs.res.Create;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.persistence.PersistentDataType;
import java.util.Map;
import static fr.shoto.sofs.SOFS.*;

public class MenuListener implements Listener {


    Map<String, PlayerS>playerZ;
    private Structuration s;
    public MenuListener(Map<String, PlayerS>playerS) {
        this.playerZ=playerS;
    }

    /**
     * @description enregistre ou Envoie une région claim quand le joueur touche un item dans l'inventaire custom
     * @param e récupère l'item touché et le joueur
     */
    @EventHandler
    public void onClickInvotory(InventoryClickEvent e ){



        if (e.getView().getTitle().equalsIgnoreCase("title Gui")){

            //if ()return;
            e.setCancelled(true);
            String command="send";

            if ( e.isLeftClick() )

            {
                Player player = (Player) e.getWhoClicked();
                String elem = e.getSlot()+ "__";
                    System.out.println(elem);
                    switch (e.getSlot()) {//e.getCurrentItem().getType()+""
                        case 0://NETHERITE_BLOCK
                            player.sendMessage("t as clicker sur  nether/retour");
                            System.out.println("test angle");
                            break;
                        case 4://REDSTONE_BLOCK
                            player.sendMessage("t as clicker sur red/activaet");
                              if(s!=null){
//todo mod                                new Create().createCompactStruct(s);
                            player.sendMessage("Votre claim : "+s.getNamed()+" est enregistré !");
                            }
                            else player.sendMessage("il faut claim une Zone");
                            break;
                        case 8://DIAMOND
                            player.sendMessage("t as clicker sur le diams/send");
                                send(player);
                            new Create().createCompactStruct(s);
                            player.sendMessage("Votre claim : "+s.getNamed()+" est enregistré !");
                            break;

                            // System.out.println(e.getCurrentItem().getType()+" pop "+e.getCurrentItem().getItemMeta().getDisplayName());


                        default:
                            System.out.println("commande: "+command);
                            break;
                    }
                }

        }}


    /**
     * Enregistre une Structuration en fonction du nom du joueur et des infos persistent,
     * puis remplie l'objet avec les blocks présent dans la zone préalablement claim
     * @param player joueur en question
     */
    private  void send(Player player)  {
        String name="nu";
        if (player.getPersistentDataContainer().has(new NamespacedKey(getPlugin(),"claimAct"+player.getName()), PersistentDataType.STRING)){
            name=player.getPersistentDataContainer().get(new NamespacedKey(getPlugin(),"claimAct"+player.getName()),PersistentDataType.STRING);
        }
if (name=="nu") {
    System.out.println("name null");
    return;
}

        Location pos2 = regionClaim.get(regionClaim.size()-1).maxLoc;
        Location pos1 =regionClaim.get(regionClaim.size()-1).minLoc;
        System.out.println("info of resclaim : "+pos1+"\n "+pos2);
        s = new Structuration(player.getName(), name);
        s=transformClaim(s, pos1,pos2, player.getWorld());
        s.removeOne(player.getWorld().getBlockAt(pos1));
        s.removeOne(player.getWorld().getBlockAt(pos2));
         System.out.println(s);
        }

    /**
     *
     * @param s La Structuration à remplir
     * @param pos1 position 1 de la claim
     * @param pos2 position 2 de la claim
     * @param world monde sur le quelle le joueur est présent
     * @return La Structuration remplie
     */
    public Structuration transformClaim(Structuration s, Location pos1, Location pos2, World world){
    /*
            *///todo terminé amélioré l algo et nétoyer la region

        System.out.println("transform claim tfc");
                boolean directionX= pos1.getX()<=pos2.getX();
                boolean directionY= pos1.getY()<=pos2.getY();
                boolean directionZ= pos1.getZ()<=pos2.getZ();
                Block air= world.getBlockAt(200, 280, 200);

        for ( double x= pos1.getX();directionX?x<=pos2.getX():x>=pos2.getX() ;x=x+(directionX?1.0:-1.0)){


            for ( double y=pos1.getY();directionY?y<=pos2.getY():y>=pos2.getY();y=y+(directionY?1:-1)) {


                for ( double z=pos1.getZ();directionZ?z<=pos2.getZ():z>=pos2.getZ();z=z+(directionZ?1:-1)) {//supp 1er elem


                    Block block = world.getBlockAt((int) x, (int) y, (int) z);
                    if (block.getType()!= air.getType()) {
                        s.addOne(block);
                           }
                }
                }}






        return s;
    }

}
