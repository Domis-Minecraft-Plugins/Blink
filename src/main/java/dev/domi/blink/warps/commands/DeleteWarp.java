package dev.domi.blink.warps.commands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import dev.domi.blink.ConfigManager;
import dev.domi.blink.Main;
import dev.domi.blink.types.Waypoint;
import dev.domi.blink.warps.WarpConfigManager;

public class DeleteWarp implements CommandExecutor, TabCompleter {

    ConfigManager configManager = Main.getConfigManager();
    WarpConfigManager warpConfigManager = configManager.getWarpConfig();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("blink.warps.delete")) {
            sender.sendMessage(configManager.getPrefix() + "§cDu hast keine Berechtigung dafür!");
            return false;
        }

        if (args.length != 1) {
            sender.sendMessage(configManager.getPrefix() + String.format("§cVerwendung: /%s <name>", label));
            return false;
        }

        String warpName = args[0];
        Waypoint warp = warpConfigManager.getWaypoints().get(warpName);

        if (warp == null) {
            sender.sendMessage(configManager.getPrefix() + "§cEin Warp mit diesem Namen existiert nicht!");
            return false;
        }

        warpConfigManager.removeWaypoint(warp);
        sender.sendMessage(configManager.getPrefix() + String.format("§aWarp §b%s §awurde gelöscht!", warpName));

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        if (args.length == 1)
            return new ArrayList<>(warpConfigManager.getWaypoints().keySet());

        return Collections.emptyList();
    }
}
