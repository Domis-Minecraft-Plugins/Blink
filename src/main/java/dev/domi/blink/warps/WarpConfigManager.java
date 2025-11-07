package dev.domi.blink.warps;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import dev.domi.blink.types.Waypoint;

public class WarpConfigManager {

    private final JavaPlugin plugin;
    private final File file;
    private final YamlConfiguration config;
    private final Map<String, Waypoint> warps = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public WarpConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "warps.yml");
        this.config = YamlConfiguration.loadConfiguration(file);

        if (!file.exists())
            saveConfig();
        loadWarps();
    }

    public Map<String, Waypoint> getWaypoints() {
        return warps;
    }

    public void loadWarps() {
        warps.clear();

        if (!config.contains("warps"))
            return;

        Set<String> keys = config.getConfigurationSection("warps").getKeys(false);
        for (String name : keys) {
            String path = "warps." + name;

            String worldName = config.getString(path + ".world");
            if (worldName == null)
                continue;

            World world = Bukkit.getWorld(worldName);
            if (world == null)
                continue;

            double x = config.getDouble(path + ".x");
            double y = config.getDouble(path + ".y");
            double z = config.getDouble(path + ".z");
            float yaw = (float) config.getDouble(path + ".yaw");
            float pitch = (float) config.getDouble(path + ".pitch");

            Location loc = new Location(world, x, y, z, yaw, pitch);
            warps.put(name, new Waypoint(name, loc));
        }
    }

    public void saveConfig() {
        try {
            config.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("An error occurred while saving warps.yml:");
            e.printStackTrace();
        }
    }

    public void addWaypoint(Waypoint waypoint) {
        String path = "warps." + waypoint.getName();
        Location loc = waypoint.getLocation();

        config.set(path + ".world", loc.getWorld().getName());
        config.set(path + ".x", loc.getX());
        config.set(path + ".y", loc.getY());
        config.set(path + ".z", loc.getZ());
        config.set(path + ".yaw", loc.getYaw());
        config.set(path + ".pitch", loc.getPitch());

        warps.put(waypoint.getName(), waypoint);
        saveConfig();
    }

    public void removeWaypoint(Waypoint waypoint) {
        config.set("warps." + waypoint.getName(), null);
        warps.remove(waypoint.getName());
        saveConfig();
    }
}
