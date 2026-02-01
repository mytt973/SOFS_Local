package fr.shoto.sofs.claimZone;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import static fr.shoto.sofs.SOFS.*;

public class ClaimManager implements Listener {
    /**
     * @desciption Sert à empêcher un joueur d'interagir avec une zone déjà claim, mais également d'enregistrer une claim
     */
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
new GamePlayer(event.getPlayer().getName());
    }



    @EventHandler
    public void onBlockBreak(BlockBreakEvent event){
        for (int x= 0;x<regionClaim.size() ; x++){
            if (regionClaim.get(x).isInArea(event.getBlock().getLocation())){
                event.setCancelled(true);
                event.getPlayer().sendMessage("cette zone est protéger");
            }}}

    @EventHandler
    public void onPlace(BlockPlaceEvent event){
        for (int x= 0;x<regionClaim.size() ; x++){
            if (regionClaim.get(x).isInArea(event.getBlock().getLocation())){
                event.setCancelled(true);
                event.getPlayer().sendMessage("cette zone est protéger");
            }}}

    @EventHandler
    public void onInteract(PlayerInteractEvent event){
        Player player= event.getPlayer();
        if(event.getAction()== Action.RIGHT_CLICK_BLOCK){
            for (int x= 0;x<regionClaim.size() ; x++){
                if (regionClaim.get(x).isInArea(event.getClickedBlock().getLocation())){
                    event.setCancelled(true);
                    player.sendMessage("cette zone est protéger");//todo the same  with water bucket
                }

            }
        }

        if(event.getAction()== Action.LEFT_CLICK_BLOCK){
            if (event.getClickedBlock() != null && event.getClickedBlock().getBlockData().getAsString().contains("iron")){
           // if(player.getItemInHand().equals( TrimMaterial.IRON)){
                event.setCancelled(true);
                GamePlayer gp = GamePlayer.gamePlayers.get(player.getName());

                if(gp.getPos1()==null){
                    gp.setPos1(event.getClickedBlock().getLocation());
                    player.sendMessage("Position 1 : claime est definie");

                    Bukkit.getScheduler().runTaskLater(getPlugin(), new Runnable() {
                        @Override
                        public void run() {
                            gp.setPos1(null);
                            gp.setPos2(null);
                        }
                    },20*60*5);
                    return;
                }
                if(gp.getPos2()==null && gp.getPos1()!=null){
                    gp.setPos2(event.getClickedBlock().getLocation());//
                    /**
                     * @info 300 est la taille Max d'un claim
                     */
                    if( gp.getPos1().distance(gp.getPos2())>300 || !gp.getPos1().getWorld().equals(gp.getPos2().getWorld())) {
                        player.sendMessage("la zone est trop grand mgl");
                        System.out.println("dist off: " + (gp.getPos1().distance(gp.getPos2())));
                        gp.setPos1(null);
                        gp.setPos2(null);
                        return;
                    }
                    gp.setCountClaim(gp.getCountClaim()+1);

                    System.out.println("dist on: " + (gp.getPos1().distance(gp.getPos2())));

                    RegionManager region = new RegionManager(gp.getPos1(),gp.getPos2(), player.getName());
                    for (int i = 0;  i <regionClaim.size();i++){
                        RegionManager regionGet = regionClaim.get(i);
                        if(regionGet.isInArea(region.maxLoc) || regionGet.isInArea(region.minLoc) || regionGet.isInArea(region.getMiddle())){
                            player.sendMessage("c deja claim ici");
                            gp.setPos1(null);
                            gp.setPos2(null);
                            return;
                        }
                    }
//15,57
                    String[] loc = new String[]{""+gp.getPos1().getX(),""+gp.getPos1().getY(),""+gp.getPos1().getZ(),
                            ""+gp.getPos2().getX(),""+gp.getPos2().getY(),""+gp.getPos2().getZ(),player.getWorld().toString(),player.getName() };
                    regionClaim.add(region);
                        configClaim.getConfig().set(player.getUniqueId()+"_"+regionClaim.size(),loc);
                        configClaim.save();


                    PersistentDataContainer data= player.getPersistentDataContainer();
                    data.set(new NamespacedKey(getPlugin(),"claimAct"+player.getName()), PersistentDataType.STRING,"_"+regionClaim.size());}//gp.getCountClaim()
                    gp.StructSend();
                    gp.setPos1(null);
                    gp.setPos2(null);
                    player.sendMessage("postion 2 ; defini");
                    player.sendMessage("region claim, "+regionClaim.size());

                }




            }

        }


    }


