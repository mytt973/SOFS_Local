package fr.shoto.sofs;

import fr.shoto.sofs.claimZone.ClaimManager;
import fr.shoto.sofs.claimZone.RegionManager;
import fr.shoto.sofs.listener.Getteur;
import fr.shoto.sofs.listener.JoinListener;
import fr.shoto.sofs.res.Request;
import fr.shoto.sofs.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.ArrayList;
import java.util.List;

public final class SOFS extends JavaPlugin implements CommandExecutor {
    private static Plugin plugin;

    public static Plugin getPlugin() {
        return plugin;
    }

    public static ConfigUtil configClaim;

    private Getteur plug;

    public static List<RegionManager> regionClaim;

    /**
     * @desciption : Lors du démarrage du jeu/plugin, cette procédure instancie le plugin
     * et les paramètre de configuration.
     * Par la suite avec la classe Request se connecte au serveur backend.
     * Puis, il enregistre les events de Getteur, MenuListener, ClaimManager, les commandes de JoinListener.
     * Enfin check s'il ne reste pas de région enregistrée dans les configs.
     */
    @Override
    public void onEnable() {
        System.out.println("Plugin is active !");
        plugin=this;
        reloadConfig();
      saveDefaultConfig();
      configClaim = new ConfigUtil(this,"config2.yml");
        ConfigUtil config = new ConfigUtil(this,"config.yml");
        config.save();

        try {
          Request.InitToken();
      }catch (Exception e){
          System.err.println("bad request ! "+e);
      }

        this.plug=new Getteur();
        this.regionClaim=new ArrayList<>();

        getServer().getPluginManager().registerEvents(this.plug,this);
        getServer().getPluginManager().registerEvents(new JoinListener(this),this);
        getServer().getPluginManager().registerEvents(new MenuListener(this.plug.getPlayers()),this);
        getServer().getPluginManager().registerEvents(new ClaimManager(), this);

for(String uuids: configClaim.getConfig().getKeys(false)){
    List<String> coo= configClaim.getConfig().getStringList(uuids);//to do lol eviter les doublons,  str+ (2) (2)
    System.out.println(coo);
    Location pos2 = new Location(Bukkit.getWorld(coo.get(6)),Double.parseDouble(coo.get(3)),Double.parseDouble(coo.get(4)),Double.parseDouble(coo.get(5)));
    Location pos1 = new Location(Bukkit.getWorld(coo.get(6)),Double.parseDouble(coo.get(0)),Double.parseDouble(coo.get(1)),Double.parseDouble(coo.get(2)));
    RegionManager region = new RegionManager(pos1, pos2, coo.get(7));
    regionClaim.add(region);
    // Plugin startup logic
}

    }

    @Override
    public void onDisable() {
        this.plug=null;
        getLogger().info("le plugin est désactiver");
        // Plugin shutdown logic
    }

      @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        try {

            if(sender instanceof Player){

            }

            if (command.getName().equalsIgnoreCase("activate")) {
              System.out.println(args[0]);
                this.plug.activate(true, sender.getName(), args[0]);

            }
            if (command.getName().equalsIgnoreCase("deactivate")) {
                System.out.println(args[0]);
                this.plug.activate(false, sender.getName(), args[0]);
            }

            if (command.getName().equalsIgnoreCase("send")) {
                if (sender instanceof Player){
                    plug.test( sender.getName());
                }
            }

            if (command.getName().equalsIgnoreCase("spam")){
                System.out.println(args[0]);
                int i= Integer.parseInt(args[0]);
                if (sender instanceof Player){
                    plug.spam( sender.getName(),i);
                }
            }

            if (command.getName().equalsIgnoreCase("menu")){
                String info=plug.getNbBlock(sender.getName())+"/5000";
                MenuCommande menu = new MenuCommande(info);
                menu.onCommand(sender,command,label,args);
            }



            return true;
        }catch (Exception e) {
            System.out.println("erreur " + e);
        }
       return false;
    }

}
