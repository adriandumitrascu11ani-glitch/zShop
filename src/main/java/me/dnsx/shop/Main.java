package me.dnsx.shop;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
    private static Economy econ = null;

    @Override
    public void onEnable() {
        if (!setupEconomy()) {
            getLogger().severe("§c[zShop] Vault or Economy plugin not found!");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getCommand("shop").setExecutor(new ShopCommand());
        getCommand("sell").setExecutor(new SellCommand()); // Added this
        getServer().getPluginManager().registerEvents(new ShopListener(), this);
        getLogger().info("§azShop enabled!");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) return false;
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) return false;
        econ = rsp.getProvider();
        return econ != null;
    }

    public static Economy getEconomy() { return econ; }
}
