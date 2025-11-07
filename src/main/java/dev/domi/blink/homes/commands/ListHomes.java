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

public class ListHomes implements CommandExecutor, TabCompleter {

    ConfigManager configManager = Main.getConfigManager();
    HomeConfigManager homeConfigManager = configManager.getHomeConfig();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(configManager.getPrefix() + "§cDiesen Befehl kannst du nicht von der Konsole ausführen!");
            return false;
        }

        Player p = (Player) sender;

        List<String> homes = homeConfigManager.getWaypoints().keySet().stream()
                .map(key -> key.substring(key.indexOf(":") + 1))
                .toList();

        if (homes.isEmpty()) {
            p.sendMessage(configManager.getPrefix() + "§cEs sind keine Homes verfügbar!");
            return true;
        }

        p.sendMessage(configManager.getPrefix() + "§aVerfügbare Homes: §b" + String.join("§7, §b", homes));

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        return Collections.emptyList();
    }
}
