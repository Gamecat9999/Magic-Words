package com.magicwords.listeners;

import com.magicwords.MagicWordsPlugin;
import com.magicwords.models.MagicWord;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {
    
    private final MagicWordsPlugin plugin;
    
    public ChatListener(MagicWordsPlugin plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        if (event.isCancelled()) return;
        
        Player player = event.getPlayer();
        String message = event.getMessage();
        
        // Check if player has basic permission
        if (!player.hasPermission("magicwords.use")) {
            return;
        }
        
        // Check if message contains magic words
        if (!plugin.getConfigManager().containsMagicWord(message)) {
            return;
        }
        
        // Find the magic word
        MagicWord magicWord = plugin.getConfigManager().findMagicWord(message);
        if (magicWord == null) return;
        
        // Check permissions for this specific magic word
        if (!player.hasPermission(magicWord.getPermission())) {
            player.sendMessage(ChatColor.RED + "✨ You don't have permission to use this magic word!");
            return;
        }
        
        // Check cooldown
        if (plugin.getCooldownManager().isOnCooldown(player, magicWord.getWord())) {
            long remaining = plugin.getCooldownManager().getRemainingCooldown(player, magicWord.getWord());
            player.sendMessage(ChatColor.YELLOW + "✨ Magic is still recharging... " + remaining + " seconds remaining.");
            return;
        }
        
        // Execute the magic effect on the main thread
        plugin.getServer().getScheduler().runTask(plugin, () -> {
            try {
                plugin.getEffectManager().executeEffect(player, magicWord);
                plugin.getCooldownManager().setCooldown(player, magicWord.getWord());
                
                // Announce usage if enabled
                if (plugin.getConfigManager().shouldAnnounceUsage()) {
                    String announcement = ChatColor.LIGHT_PURPLE + "✨ " + player.getName() + 
                        " cast: " + ChatColor.YELLOW + "\"" + magicWord.getWord() + "\"";
                    plugin.getServer().broadcastMessage(announcement);
                }
                
            } catch (Exception e) {
                player.sendMessage(ChatColor.RED + "✨ The magic backfired! Please try again.");
                plugin.getLogger().warning("Error executing magic word: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}