package com.magicwords.commands;

import com.magicwords.MagicWordsPlugin;
import com.magicwords.models.MagicWord;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Map;

public class MagicWordsCommand implements CommandExecutor {
    
    private final MagicWordsPlugin plugin;
    
    public MagicWordsCommand(MagicWordsPlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }
        
        switch (args[0].toLowerCase()) {
            case "reload":
                if (!sender.hasPermission("magicwords.admin")) {
                    sender.sendMessage(ChatColor.RED + "✨ You don't have permission to reload the configuration!");
                    return true;
                }
                plugin.getConfigManager().loadConfig();
                sender.sendMessage(ChatColor.GREEN + "✨ MagicWords configuration reloaded!");
                break;
                
            case "list":
                if (!sender.hasPermission("magicwords.use")) {
                    sender.sendMessage(ChatColor.RED + "✨ You don't have permission to view magic words!");
                    return true;
                }
                listMagicWords(sender);
                break;
                
            case "clear":
                if (sender instanceof Player && sender.hasPermission("magicwords.admin")) {
                    plugin.getCooldownManager().clearCooldowns((Player) sender);
                    sender.sendMessage(ChatColor.GREEN + "✨ Your cooldowns have been cleared!");
                } else {
                    sender.sendMessage(ChatColor.RED + "✨ You don't have permission to clear cooldowns!");
                }
                break;
                
            case "help":
            default:
                sendHelp(sender);
                break;
        }
        
        return true;
    }
    
    private void sendHelp(CommandSender sender) {
        sender.sendMessage(ChatColor.LIGHT_PURPLE + "=== ✨ MagicWords Help ✨ ===");
        sender.sendMessage(ChatColor.YELLOW + "/magicwords list" + ChatColor.WHITE + " - View all available magic words");
        sender.sendMessage(ChatColor.YELLOW + "/magicwords help" + ChatColor.WHITE + " - Show this help message");
        
        if (sender.hasPermission("magicwords.admin")) {
            sender.sendMessage(ChatColor.GOLD + "/magicwords reload" + ChatColor.WHITE + " - Reload configuration");
            sender.sendMessage(ChatColor.GOLD + "/magicwords clear" + ChatColor.WHITE + " - Clear your cooldowns");
        }
        
        sender.sendMessage(ChatColor.AQUA + "Simply type magic words in chat to cast spells!");
        sender.sendMessage(ChatColor.GRAY + "Example: Type 'heal my wounds' to restore your health");
    }
    
    private void listMagicWords(CommandSender sender) {
        Map<String, MagicWord> words = plugin.getConfigManager().getMagicWords();
        
        sender.sendMessage(ChatColor.LIGHT_PURPLE + "=== ✨ Available Magic Words ✨ ===");
        
        int count = 0;
        for (MagicWord word : words.values()) {
            if (sender.hasPermission(word.getPermission())) {
                count++;
                sender.sendMessage(ChatColor.YELLOW + "\"" + word.getWord() + "\"" + 
                    ChatColor.GRAY + " - " + word.getDescription());
            }
        }
        
        if (count == 0) {
            sender.sendMessage(ChatColor.RED + "✨ You don't have permission to use any magic words!");
        } else {
            sender.sendMessage(ChatColor.AQUA + "You have access to " + count + " magic words!");
            sender.sendMessage(ChatColor.GRAY + "Type any of these phrases in chat to cast magic!");
        }
    }
}