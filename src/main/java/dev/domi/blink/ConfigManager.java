package dev.domi.blink;

import java.io.File;
import java.io.IOException;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import dev.domi.blink.homes.HomeConfigManager;
import dev.domi.blink.warps.WarpConfigManager;

public class ConfigManager {

    private final JavaPlugin plugin;
    private final File configFile;
    private final YamlConfiguration config;

    private final WarpConfigManager warpConfig;
    private final HomeConfigManager homeConfig;


    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;

        this.configFile = new File(plugin.getDataFolder(), "config.yml");
        this.config = YamlConfiguration.loadConfiguration(configFile);

        warpConfig = new WarpConfigManager(plugin);
        homeConfig = new HomeConfigManager(plugin);

        if (!configFile.exists()) {
            config.set("prefix", getPrefix());
            config.set("cooldown", getCooldownTime());
            config.set("max-homes", getMaxHomes());
            saveConfig();
        }
    }

    public void saveConfig() {
        try {
            config.save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("An error occurred while saving config.yml:");
            e.printStackTrace();
        }
    }

    public String getPrefix() {
        return config.getString("prefix", "§7[§bBlink§7] §7");
    }

    public int getCooldownTime() {
        return config.getInt("cooldown", 5);
    }

    public int getMaxHomes() {
        return config.getInt("max-homes", 3);
    }

    public WarpConfigManager getWarpConfig() {
        return warpConfig;
    }

    public HomeConfigManager getHomeConfig() {
        return homeConfig;
    }
}
