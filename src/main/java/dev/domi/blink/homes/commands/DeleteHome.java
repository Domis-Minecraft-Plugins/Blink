package dev.domi.blink.homes.commands;

import java.util.Collections;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import dev.domi.blink.ConfigManager;
import dev.domi.blink.Main;
import dev.domi.blink.homes.HomeConfigManager;
import dev.domi.blink.types.Waypoint;

public class DeleteHome implements CommandExecutor, TabCompleter {

    ConfigManager configManager = Main.getConfigManager();
    HomeConfigManager homeConfigManager = configManager.getHomeConfig();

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

        String homeName = args[0];
        Waypoint home = homeConfigManager.getWaypoints().get(String.format("%s:%s", p.getUniqueId(), homeName));

        if (home == null) {
            sender.sendMessage(configManager.getPrefix() + "§cEin Home mit diesem Namen existiert nicht!");
            return false;
        }

        homeConfigManager.removeWaypoint(home);
        p.sendMessage(configManager.getPrefix() + String.format("§aHome §b%s §awurde gelöscht!", homeName));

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
