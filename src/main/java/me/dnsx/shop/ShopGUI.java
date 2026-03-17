package me.dnsx.shop;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

public class ShopGUI {
    public static void openMainMenu(Player player) {
        // 27 slots (3 rows)
        Inventory inv = Bukkit.createInventory(null, 27, "§8sʜᴏᴘ");

        // The 5 Categories centered in the middle row
        inv.setItem(11, createItem(Material.END_STONE, "§e§lᴇɴᴅ"));
        inv.setItem(12, createItem(Material.NETHERRACK, "§c§lɴᴇᴛʜᴇʀ"));
        inv.setItem(13, createItem(Material.TOTEM_OF_UNDYING, "§6§lɢᴇᴀʀ"));
        inv.setItem(14, createItem(Material.COOKED_BEEF, "§a§lғᴏᴏᴅ"));
        inv.setItem(15, createItem(Material.AMETHYST_SHARD, "§d§lʙʟᴏᴄᴋs"));

        player.openInventory(inv);
    }

    private static ItemStack createItem(Material mat, String name) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList("§7Click to open category"));
        item.setItemMeta(meta);
        return item;
    }
}
