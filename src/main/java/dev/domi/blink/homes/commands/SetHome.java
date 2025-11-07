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

public class SetHome implements CommandExecutor, TabCompleter  {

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

        long playerHomeCount = homeConfigManager.getWaypoints().keySet().stream()
            .filter(k -> k.startsWith(p.getUniqueId().toString() + ":"))
            .count();
        
        int maxHomes = configManager.getMaxHomes();

        if (playerHomeCount >= maxHomes) {
            p.sendMessage(configManager.getPrefix() + String.format("§cDu hast bereits die maximale Anzahl von §6%d §cHomes erreicht!", maxHomes));
            return false;
        }

        String homeName = args[0];

        if (homeConfigManager.getWaypoints().containsKey(String.format("%s:%s", p.getUniqueId(), homeName))) {
            p.sendMessage(configManager.getPrefix() + "§cEin Home mit diesem Namen existiert bereits!");
            return false;
        }

        homeConfigManager.addWaypoint(new Waypoint(homeName, p.getLocation(), p.getUniqueId()));
        p.sendMessage(configManager.getPrefix() + String.format("§aHome §b%s §awurde gesetzt!", homeName));

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        return Collections.emptyList();
    }
}
