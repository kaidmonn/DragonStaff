package me.kaidmonn.handlers;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class MaceHandler {

    public static ItemStack getLightMace() {
        ItemStack item = new ItemStack(Material.MACE);
        ItemMeta meta = item.getItemMeta();
        
        if (meta != null) {
            // Название без курсива
            meta.displayName(Component.text("Легкая булава")
                .color(NamedTextColor.YELLOW)
                .decoration(TextDecoration.ITALIC, false));
            
            // CustomModelData для ресурспака (например, 1003)
            meta.setCustomModelData(1003);
            
            // Добавляем зачарования: Плотность (DENSITY) и Порыв ветра (WIND_BURST)
            meta.addEnchant(Enchantment.DENSITY, 3, true);
            meta.addEnchant(Enchantment.WIND_BURST, 2, true);
            
            // Скрываем зачарования, чтобы описание было пустым
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            
            item.setItemMeta(meta);
        }
        return item;
    }
}