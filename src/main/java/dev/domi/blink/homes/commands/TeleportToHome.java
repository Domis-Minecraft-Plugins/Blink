package dev.domi.blink.homes.commands;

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
import dev.domi.blink.homes.HomeConfigManager;
import dev.domi.blink.types.Waypoint;

public class TeleportToHome implements CommandExecutor, TabCompleter {

    ConfigManager configManager = Main.getConfigManager();
    HomeConfigManager homeConfigManager = configManager.getHomeConfig();

    private final Map<UUID, Long> cooldowns = new HashMap<>();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(configManager.getPrefix() + "§cDiesen Befehl kannst du nicht von der Konsole ausführen!");
            return false;
        }

        Player p = (Player) sender;

        if (args.length != 1) {
            sender.sendMessage(configManager.getPrefix() + String.format("§cVerwendung: /%s <name>", label));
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

        String homeName = args[0];
        Waypoint home = homeConfigManager.getWaypoints().get(String.format("%s:%s", p.getUniqueId(), homeName));

        if (home == null) {
            sender.sendMessage(configManager.getPrefix() + "§cEin Home mit diesem Namen existiert nicht!");
            return false;
        }

        p.teleport(home.getLocation());
        p.sendMessage(configManager.getPrefix() + String.format("§aDu wurdest zum Home §6%s §ateleportiert!", home.getName()));
        cooldowns.put(p.getUniqueId(), now + cooldownSeconds * 1000L);

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        if (args.length == 1) {
            return homeConfigManager.getWaypoints().keySet().stream()
                    .map(key -> key.substring(key.indexOf(":") + 1))
                    .toList();
        }

        return Collections.emptyList();
    }
}
