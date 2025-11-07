package dev.domi.blink.homes;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import dev.domi.blink.types.Waypoint;

public class HomeConfigManager {

    private final JavaPlugin plugin;
    private final File file;
    private final YamlConfiguration config;
    private final Map<String, Waypoint> homes = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public HomeConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "homes.yml");
        this.config = YamlConfiguration.loadConfiguration(file);

        if (!file.exists())
            saveConfig();
        loadHomes();
    }

    public Map<String, Waypoint> getWaypoints() {
        return homes;
    }

    public void loadHomes() {
    homes.clear();

    if (!config.contains("homes"))
        return;

    for (String ownerKey : config.getConfigurationSection("homes").getKeys(false)) {
        UUID owner = null;
        try {
            owner = UUID.fromString(ownerKey);
        } catch (IllegalArgumentException e) {
            plugin.getLogger().warning("Invalid UUID in homes.yml: " + ownerKey);
            continue;
        }

        Set<String> homeNames = config.getConfigurationSection("homes." + ownerKey).getKeys(false);
        for (String name : homeNames) {
            String path = "homes." + ownerKey + "." + name;

            String worldName = config.getString(path + ".world");
            if (worldName == null) continue;

            World world = Bukkit.getWorld(worldName);
            if (world == null) continue;

            double x = config.getDouble(path + ".x");
            double y = config.getDouble(path + ".y");
            double z = config.getDouble(path + ".z");
            float yaw = (float) config.getDouble(path + ".yaw");
            float pitch = (float) config.getDouble(path + ".pitch");

            Location loc = new Location(world, x, y, z, yaw, pitch);
            homes.put(String.format("%s:%s", owner, name), new Waypoint(name, loc, owner));
        }
    }
}


    public void saveConfig() {
        try {
            config.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("An error occurred while saving homes.yml:");
            e.printStackTrace();
        }
    }

    public void addWaypoint(Waypoint waypoint) {
        String path = String.format("homes.%s.%s", waypoint.getOwner(), waypoint.getName());
        Location loc = waypoint.getLocation();

        config.set(path + ".world", loc.getWorld().getName());
        config.set(path + ".x", loc.getX());
        config.set(path + ".y", loc.getY());
        config.set(path + ".z", loc.getZ());
        config.set(path + ".yaw", loc.getYaw());
        config.set(path + ".pitch", loc.getPitch());

        homes.put(String.format("%s:%s", waypoint.getOwner(), waypoint.getName()), waypoint);
        saveConfig();
    }

    public void removeWaypoint(Waypoint waypoint) {
        config.set(String.format("homes.%s.%s", waypoint.getOwner(), waypoint.getName()), null);
        homes.remove(String.format("%s:%s", waypoint.getOwner(), waypoint.getName()));
        saveConfig();
    }
}
