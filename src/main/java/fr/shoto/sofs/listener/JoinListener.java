package fr.shoto.sofs.listener;

import fr.shoto.sofs.SOFS;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {
    /**
     * Envoie un simple message enregistré dans le dossier config.yml, lorsqu'un joueur ce connect
     */
    private final SOFS plugin;

    public JoinListener(SOFS plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void join2(PlayerJoinEvent e){
this.plugin.getConfig().getString("join-message");


    }

}
