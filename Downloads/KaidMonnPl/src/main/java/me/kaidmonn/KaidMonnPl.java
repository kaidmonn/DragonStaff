package me.kaidmonn;

import me.kaidmonn.handlers.MaceHandler;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public class KaidMonnPl extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getCommand("km").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player player && args.length > 0 && args[0].equalsIgnoreCase("get")) {
                player.getInventory().addItem(MaceHandler.getLightMace());
                player.sendMessage("Легкая булава получена!");
                return true;
            }
            return false;
        });
    }

    @EventHandler
    public void onMaceInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        // Проверяем: нажатие ПКМ, предмет - булава, и у неё нужный CustomModelData
        if (item != null && item.getType() == Material.MACE && 
            (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK)) {
            
            if (item.hasItemMeta() && item.getItemMeta().getCustomModelData() == 1003) {
                
                // Проверка кулдауна (стандартный майнкрафтовский кулдаун на предмет)
                if (player.getCooldown(Material.MACE) <= 0) {
                    
                    // Подкидываем игрока (вектор вверх). Значение 1.5 ~ 20 блоков
                    player.setVelocity(new Vector(0, 1.5, 0));
                    
                    // Эффект звука ветра
                    player.getWorld().playSound(player.getLocation(), Sound.ENTITY_WIND_CHARGE_THROW, 1.0f, 1.2f);
                    
                    // Устанавливаем кулдаун 20 секунд (20 секунд * 20 тиков = 400)
                    player.setCooldown(Material.MACE, 400);
                    
                } else {
                    player.sendMessage("Способность еще перезаряжается!");
                }
            }
        }
    }
}