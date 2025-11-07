package dev.domi.blink.warps.commands;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

import dev.domi.blink.ConfigManager;
import dev.domi.blink.Main;
import dev.domi.blink.warps.WarpConfigManager;

public class ListWarps implements CommandExecutor, TabCompleter {

    ConfigManager configManager = Main.getConfigManager();
    WarpConfigManager warpConfigManager = configManager.getWarpConfig();

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        Set<String> warps = warpConfigManager.getWaypoints().keySet();

        if (warps.isEmpty()) {
            sender.sendMessage(configManager.getPrefix() + "§cEs sind keine Warps verfügbar!");
            return true;
        }

        sender.sendMessage(configManager.getPrefix() + "§aVerfügbare Warps: §b" + String.join("§7, §b", warps));

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String alias, String[] args) {
        return Collections.emptyList();
    }
}
