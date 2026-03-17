package me.dnsx.shop;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

public class BlockShop {
    public static void open(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8sʜᴏᴘ » ʙʟᴏᴄᴋs");

        // Example Items: Material, Name, Buy Price
        addItem(inv, 10, Material.GRASS_BLOCK, "§aGrass Block", 10.0);
        addItem(inv, 11, Material.OAK_LOG, "§6Oak Log", 5.0);
        addItem(inv, 12, Material.COBBLESTONE, "§7Cobblestone", 2.0);
        addItem(inv, 13, Material.GLASS, "§fGlass", 4.0);
        addItem(inv, 14, Material.STONE_BRICKS, "§8Stone Bricks", 3.0);

        // Back Button
        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta meta = back.getItemMeta();
        meta.setDisplayName("§c« Back");
        back.setItemMeta(meta);
        inv.setItem(22, back);

        player.openInventory(inv);
    }

    private static void addItem(Inventory inv, int slot, Material mat, String name, double price) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(
            "§7---",
            "§fBuy 1: §b$" + price,
            "§fBuy 64: §b$" + (price * 64),
            "§7---",
            "§eLeft-Click to buy 1",
            "§eRight-Click to buy 64"
        ));
        item.setItemMeta(meta);
        inv.setItem(slot, item);
    }
}
