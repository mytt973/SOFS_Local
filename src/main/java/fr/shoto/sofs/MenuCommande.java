package fr.shoto.sofs;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import java.util.List;
import static fr.shoto.sofs.SOFS.getPlugin;
import static org.bukkit.inventory.ItemType.*;

public class MenuCommande implements CommandExecutor {

    private String dataElse="none";
    public MenuCommande(String dataElse) {
        this.dataElse=dataElse;
    }

    /**
     * Permet de personnaliser l'inventaire custom avec 4 items
     * Mais également grâce à getPersistentDataContainer de voir ou enregistrer
     * si le joueur, c'est déjà connecter à l'app web ou permet de voir son mot de passe (temporaire)
     *
     * @param sender Source of the command
     * @param command Command which was executed
     * @param s Alias of the command which was used
     * @param strings Passed command arguments
     * @return
     */
    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {
        if (sender instanceof Player player) {
          String dat=":)";
            if (player.getPersistentDataContainer().has(new NamespacedKey(getPlugin(),"kke"+player.getName()), PersistentDataType.STRING)){
                dat=player.getPersistentDataContainer().get(new NamespacedKey(getPlugin(),"kke"+player.getName()),PersistentDataType.STRING);
            }

            String det=":(";
            if (player.getPersistentDataContainer().has(new NamespacedKey(getPlugin(),"claimAct"+player.getName()), PersistentDataType.STRING)){
                det=player.getPersistentDataContainer().get(new NamespacedKey(getPlugin(),"claimAct"+player.getName()),PersistentDataType.STRING);
            }


            Inventory menu = Bukkit.createInventory(player, 9,"title Gui");
            ItemStack netheri = (NETHERITE_BLOCK.createItemStack()  );
            ItemStack redStone = (REDSTONE_BLOCK.createItemStack());
            ItemStack diamon =  (DIAMOND.createItemStack());
            ItemStack rocket =  (FIREWORK_ROCKET.createItemStack());

            ItemMeta meta = netheri.getItemMeta();
            meta.setDisplayName("desacivate");
            meta.setLore(List.of("desactive la stucte active "));
            netheri.setItemMeta(meta);

             meta = redStone.getItemMeta();
            meta.setDisplayName("activate");
            meta.setLore(List.of("active le mode stucture "));
            redStone.setItemMeta(meta);

            meta = rocket.getItemMeta();
            meta.setDisplayName(dataElse);
            meta.setLore(List.of(dat));
            rocket.setItemMeta(meta);


            meta = diamon.getItemMeta();
            meta.setDisplayName("send");
            meta.setLore(List.of("envoie la structure active nb_"+det));
            diamon.setItemMeta(meta);

            menu.setItem(0,netheri);
            menu.setItem(4,redStone);
            menu.setItem(8,diamon);
            menu.setItem(1,rocket);
            player.openInventory(menu);
        }
        return false;
    }
}
