package dev.domi.blink.warps.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import dev.domi.blink.ConfigManager;
import dev.domi.blink.Main;
import dev.domi.blink.types.Waypoint;
import dev.domi.blink.warps.WarpConfigManager;

public class TeleportToWarp implements CommandExecutor, TabCompleter  {

    ConfigManager configManager = Main.getConfigManager();
    WarpConfigManager warpConfigManager = configManager.getWarpConfig();

    private final Map<UUID, Long> cooldowns = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(configManager.getPrefix() + "§cDiesen Befehl kannst du nicht von der Konsole ausführen!");
            return false;
        }

        Player p = (Player) sender;

        if (args.length != 1) {
            p.sendMessage(configManager.getPrefix() + String.format("§cVerwendung: /%s <name>", label));
            return false;
        }

        int cooldownSeconds = configManager.getCooldownTime();
        long now = System.currentTimeMillis();
        long nextAllowed = cooldowns.getOrDefault(p.getUniqueId(), 0L);

        if (now < nextAllowed) {
            double remaining = (nextAllowed - now) / 1000.0;
            p.sendMessage(configManager.getPrefix() + String.format("§cDu musst noch §6%s §cSekunden warten, bevor du erneut teleportieren kannst!", String.format("%.1f", remaining)));
            return false;
        }

        Waypoint warp = warpConfigManager.getWaypoints().get(args[0]);

        if (warp == null) {
            p.sendMessage(configManager.getPrefix() + "§cEin Warp mit diesem Namen existiert nicht!");
            return false;
        }

        p.teleport(warp.getLocation());
        p.sendMessage(configManager.getPrefix() + String.format("§aDu wurdest zum Warp §6%s §ateleportiert!", warp.getName()));
        cooldowns.put(p.getUniqueId(), now + cooldownSeconds * 1000L);

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        if (args.length == 1)
            return new ArrayList<>(warpConfigManager.getWaypoints().keySet());
    
        return Collections.emptyList();
    }
}
