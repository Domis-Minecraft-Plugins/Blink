package dev.domi.blink.warps.commands;

import java.util.Collections;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import dev.domi.blink.ConfigManager;
import dev.domi.blink.Main;
import dev.domi.blink.types.Waypoint;
import dev.domi.blink.warps.WarpConfigManager;

public class SetWarp implements CommandExecutor, TabCompleter  {

    ConfigManager configManager = Main.getConfigManager();
    WarpConfigManager warpConfigManager = configManager.getWarpConfig();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(configManager.getPrefix() + "§cDiesen Befehl kannst du nicht von der Konsole ausführen!");
            return false;
        }

        Player p = (Player) sender;

        if (!p.hasPermission("blink.warps.add")) {
            p.sendMessage(configManager.getPrefix() + "§cDu hast keine Berechtigung dafür!");
            return false;
        }

        if (args.length != 1) {
            p.sendMessage(configManager.getPrefix() + String.format("§cVerwendung: /%s <name>", label));
            return false;
        }

        String warpName = args[0];

        if (warpConfigManager.getWaypoints().containsKey(warpName)) {
            p.sendMessage(configManager.getPrefix() + "§cEin Warp mit diesem Namen existiert bereits!");
            return false;
        }

        warpConfigManager.addWaypoint(new Waypoint(warpName, p.getLocation()));
        p.sendMessage(configManager.getPrefix() + String.format("§aWarp §b%s §awurde gesetzt!", warpName));

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        return Collections.emptyList();
    }
}
