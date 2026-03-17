package me.dnsx.shop;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class SellGUI {
    public static void open(Player player) {
        // 54 slots = Double Chest size
        Inventory inv = Bukkit.createInventory(null, 54, "§8sᴇʟʟ ɪᴛᴇᴍs");
        player.openInventory(inv);
    }
}
