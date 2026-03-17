package me.dnsx.shop;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ShopListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        String title = event.getView().getTitle();
        if (!title.contains("§8")) return;
        event.setCancelled(true);
        if (event.getCurrentItem() == null) return;

        Player player = (Player) event.getWhoClicked();
        ItemStack clicked = event.getCurrentItem();

        // Navigation logic for the 5 centered categories
        if (title.equals("§8sʜᴏᴘ")) {
            Material type = clicked.getType();
            if (type == Material.END_STONE) SpecialtyShop.openEnd(player);
            else if (type == Material.NETHERRACK) SpecialtyShop.openNether(player);
            else if (type == Material.TOTEM_OF_UNDYING) GearShop.openGear(player);
            else if (type == Material.COOKED_BEEF) GearShop.openFood(player);
            else if (type == Material.AMETHYST_SHARD) BlockShop.open(player);
            return;
        }

        // Buy GUI Adjustment Logic
        if (title.contains("ʙᴜʏɪɴɢ")) {
            ItemStack centerItem = event.getInventory().getItem(13);
            int amount = centerItem.getAmount();
            String name = clicked.getItemMeta().getDisplayName();

            if (clicked.getType() == Material.LIME_STAINED_GLASS_PANE) {
                if (name.contains("10")) amount = Math.min(64, amount + 10);
                else if (name.equals("§a§l1")) amount = Math.min(64, amount + 1);
                else amount = 64;
            } else if (clicked.getType() == Material.RED_STAINED_GLASS_PANE) {
                if (name.contains("10")) amount = Math.max(1, amount - 10);
                else if (name.equals("§c§l1")) amount = Math.max(1, amount - 1);
                else amount = 1;
            } else if (clicked.getType() == Material.LIME_TERRACOTTA) {
                processPurchase(player, centerItem);
                return;
            } else if (clicked.getType() == Material.RED_TERRACOTTA) {
                player.closeInventory();
                return;
            }
            centerItem.setAmount(amount);
            return;
        }

        if (clicked.getType() == Material.ARROW) { ShopGUI.openMainMenu(player); return; }
        
        if (title.contains("»")) {
            double price = getPriceFromLore(clicked);
            if (price > 0) BuyGUI.open(player, clicked, price);
        }
    }

    private void processPurchase(Player player, ItemStack item) {
        // Inventory Full Check
        if (player.getInventory().firstEmpty() == -1) {
            String msg = "§cYour inventory is full.";
            player.sendMessage(msg);
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(msg));
            return;
        }

        double pricePerOne = getPriceFromLore(player.getOpenInventory().getTopInventory().getItem(23));
        double total = pricePerOne * item.getAmount();
        
        // Economy Check
        if (Main.getEconomy().getBalance(player) >= total) {
            Main.getEconomy().withdrawPlayer(player, total);
            player.getInventory().addItem(new ItemStack(item.getType(), item.getAmount()));
            
            // Exact message from Chat box photo: You bought [amount] [Item] for 0
            String successMsg = "§fYou bought §b" + item.getAmount() + " " + item.getType().name().replace("_", " ") + " §ffor §a$" + (int)total;
            player.sendMessage(successMsg);
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(successMsg));
            
            player.closeInventory();
        } else {
            String failMsg = "§cYou don't have enough money.";
            player.sendMessage(failMsg);
            player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(failMsg));
        }
    }

    private double getPriceFromLore(ItemStack item) {
        try {
            for (String line : item.getItemMeta().getLore()) {
                if (line.contains("$")) return Double.parseDouble(line.substring(line.indexOf("$") + 1));
            }
        } catch (Exception e) {}
        return 0.0;
    }
}
