package me.dnsx.shop;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

public class GearShop {
    public static void openGear(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8sʜᴏᴘ » ɢᴇᴀʀ");
        // Exact items from Gear Shop photo
        addItem(inv, 10, Material.NETHERITE_SWORD, "Netherite Sword", 3000.0);
        addItem(inv, 11, Material.TOTEM_OF_UNDYING, "Totem of Undying", 5000.0);
        addItem(inv, 12, Material.NETHERITE_INGOT, "Netherite Ingot", 2000.0);
        addItem(inv, 13, Material.DIAMOND_CHESTPLATE, "Diamond Chestplate", 1000.0);
        addItem(inv, 14, Material.EXPERIENCE_BOTTLE, "XP Bottle", 50.0);
        addItem(inv, 15, Material.GOLDEN_APPLE, "Golden Apple", 100.0);
        addItem(inv, 16, Material.ENCHANTED_GOLDEN_APPLE, "God Apple", 5000.0);

        addBackButton(inv);
        player.openInventory(inv);
    }

    public static void openFood(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8sʜᴏᴘ » ғᴏᴏᴅ");
        // Exact items from Food Shop photo
        addItem(inv, 10, Material.COOKED_BEEF, "Steak", 10.0);
        addItem(inv, 11, Material.GOLDEN_CARROT, "Golden Carrot", 25.0);
        addItem(inv, 12, Material.COOKED_PORKCHOP, "Cooked Porkchop", 10.0);
        addItem(inv, 13, Material.APPLE, "Apple", 2.0);
        addItem(inv, 14, Material.SWEET_BERRIES, "Sweet Berries", 5.0);
        addItem(inv, 15, Material.GLOW_BERRIES, "Glow Berries", 10.0);
        addItem(inv, 16, Material.CHORUS_FRUIT, "Chorus Fruit", 25.0);

        addBackButton(inv);
        player.openInventory(inv);
    }

    private static void addItem(Inventory inv, int slot, Material mat, String name, double price) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName("§f" + name);
        meta.setLore(Arrays.asList("§7---", "§fPrice: §b$" + price, "§7---", "§eClick to Buy"));
        item.setItemMeta(meta);
        inv.setItem(slot, item);
    }

    private static void addBackButton(Inventory inv) {
        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta meta = back.getItemMeta();
        meta.setDisplayName("§c« Back");
        back.setItemMeta(meta);
        inv.setItem(22, back);
    }
}
