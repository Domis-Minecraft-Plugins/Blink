package dev.domi.blink;

import org.bukkit.plugin.java.JavaPlugin;

import dev.domi.blink.homes.commands.DeleteHome;
import dev.domi.blink.homes.commands.ListHomes;
import dev.domi.blink.homes.commands.SetHome;
import dev.domi.blink.homes.commands.TeleportToHome;
import dev.domi.blink.warps.commands.DeleteWarp;
import dev.domi.blink.warps.commands.ListWarps;
import dev.domi.blink.warps.commands.SetWarp;
import dev.domi.blink.warps.commands.TeleportToWarp;

public class Main extends JavaPlugin {

    private static Main instance;
    private static ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;
        configManager = new ConfigManager(this);

        getCommand("add-warp").setExecutor(new SetWarp());
        getCommand("delete-warp").setExecutor(new DeleteWarp());
        getCommand("list-warps").setExecutor(new ListWarps());
        getCommand("warp").setExecutor(new TeleportToWarp());

        getCommand("add-home").setExecutor(new SetHome());
        getCommand("delete-home").setExecutor(new DeleteHome());
        getCommand("list-homes").setExecutor(new ListHomes());
        getCommand("home").setExecutor(new TeleportToHome());
    }

    @Override
    public void onDisable() {
    }

    public static Main getInstance() {
        return instance;
    }

    public static ConfigManager getConfigManager() {
        return configManager;
    }
}
