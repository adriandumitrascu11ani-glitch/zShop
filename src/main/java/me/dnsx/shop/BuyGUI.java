package me.dnsx.shop;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Arrays;

public class BuyGUI {
    public static void open(Player player, ItemStack itemToBuy, double pricePerOne) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8ʙᴜʏɪɴɢ " + itemToBuy.getType().name());

        ItemStack display = itemToBuy.clone();
        display.setAmount(1); // Middle starts at 1
        inv.setItem(13, display);

        // Buttons match your "Buy Gui" diagram
        inv.setItem(10, createBtn(Material.RED_STAINED_GLASS_PANE, "§c§l64", "§7Set to 1"));
        inv.setItem(11, createBtn(Material.RED_STAINED_GLASS_PANE, "§c§l10", "§7Remove 10"));
        inv.setItem(12, createBtn(Material.RED_STAINED_GLASS_PANE, "§c§l1", "§7Remove 1"));

        inv.setItem(14, createBtn(Material.LIME_STAINED_GLASS_PANE, "§a§l1", "§7Add 1"));
        inv.setItem(15, createBtn(Material.LIME_STAINED_GLASS_PANE, "§a§l10", "§7Add 10"));
        inv.setItem(16, createBtn(Material.LIME_STAINED_GLASS_PANE, "§a§l64", "§7Set to 64"));

        // Confirm/Cancel buttons from bottom of photo
        inv.setItem(21, createBtn(Material.RED_TERRACOTTA, "§c§lCANCEL", "§7Click to cancel"));
        inv.setItem(23, createBtn(Material.LIME_TERRACOTTA, "§a§lCONFIRM", "§7Click to buy", "§fPrice: §b$" + pricePerOne));

        player.openInventory(inv);
    }

    private static ItemStack createBtn(Material mat, String name, String... lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(Arrays.asList(lore));
        item.setItemMeta(meta);
        return item;
    }
}
