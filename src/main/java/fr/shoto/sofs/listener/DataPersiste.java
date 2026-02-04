package fr.shoto.sofs.listener;

import fr.shoto.sofs.SOFS;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class DataPersiste implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(sender instanceof Player){
            Player p =(((Player) sender).getPlayer());
           ItemStack itemStack= p.getInventory().getItemInMainHand();
           ItemMeta itemMeta= itemStack.getItemMeta();
            if (itemMeta != null) {
                PersistentDataContainer data= itemMeta.getPersistentDataContainer();
                if (data.has(new NamespacedKey(SOFS.getPlugin(),"message"), PersistentDataType.STRING)){
                     p.sendMessage(ChatColor.AQUA+": "+data.get(new NamespacedKey(SOFS.getPlugin(),"message"), PersistentDataType.STRING));
                }else {
                    data.set(new NamespacedKey(SOFS.getPlugin(),"message"), PersistentDataType.STRING,"oklm le sang");
                    itemStack.setItemMeta(itemMeta);
                }

            }
        }
        return true;
    }
}
