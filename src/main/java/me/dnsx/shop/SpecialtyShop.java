package me.dnsx.shop;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

public class SpecialtyShop {
    public static void openEnd(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8sʜᴏᴘ » ᴇɴᴅ");
        // Exact items from End Shop photo
        addItem(inv, 10, Material.END_STONE, "End Stone", 10.0);
        addItem(inv, 11, Material.ELYTRA, "Elytra", 5000.0);
        addItem(inv, 12, Material.DRAGON_BREATH, "Dragon Breath", 200.0);
        addItem(inv, 13, Material.CHORUS_FRUIT, "Chorus Fruit", 25.0);
        addItem(inv, 14, Material.PURPUR_BLOCK, "Purpur Block", 20.0);
        addItem(inv, 15, Material.SHULKER_SHELL, "Shulker Shell", 500.0);
        addItem(inv, 16, Material.OBSIDIAN, "Obsidian", 75.0);

        addBackButton(inv);
        player.openInventory(inv);
    }

    public static void openNether(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8sʜᴏᴘ » ɴᴇᴛʜᴇʀ");
        // Exact items from Nether Shop photo
        addItem(inv, 10, Material.NETHERRACK, "Netherrack", 5.0);
        addItem(inv, 11, Material.BLAZE_ROD, "Blaze Rod", 100.0);
        addItem(inv, 12, Material.GHAST_TEAR, "Ghast Tear", 250.0);
        addItem(inv, 13, Material.QUARTZ, "Quartz", 20.0);
        addItem(inv, 14, Material.SOUL_SAND, "Soul Sand", 15.0);
        addItem(inv, 15, Material.GLOWSTONE, "Glowstone", 50.0);
        addItem(inv, 16, Material.CRYING_OBSIDIAN, "Crying Obsidian", 150.0);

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
