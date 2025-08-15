package com.magicwords.managers;

import com.magicwords.MagicWordsPlugin;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CooldownManager {
    
    private final MagicWordsPlugin plugin;
    private final Map<UUID, Map<String, Long>> playerCooldowns;
    private final Map<UUID, Long> globalCooldowns;
    
    public CooldownManager(MagicWordsPlugin plugin) {
        this.plugin = plugin;
        this.playerCooldowns = new HashMap<>();
        this.globalCooldowns = new HashMap<>();
    }
    
    public boolean isOnCooldown(Player player, String magicWord) {
        UUID playerId = player.getUniqueId();
        
        // Check if player has bypass permission
        if (player.hasPermission("magicwords.bypass")) {
            return false;
        }
        
        // Check global cooldown
        long currentTime = System.currentTimeMillis();
        if (globalCooldowns.containsKey(playerId)) {
            long lastUse = globalCooldowns.get(playerId);
            int globalCooldown = plugin.getConfigManager().getGlobalCooldown() * 1000;
            if (currentTime - lastUse < globalCooldown) {
                return true;
            }
        }
        
        // Check specific magic word cooldown
        if (playerCooldowns.containsKey(playerId)) {
            Map<String, Long> wordCooldowns = playerCooldowns.get(playerId);
            if (wordCooldowns.containsKey(magicWord)) {
                long lastUse = wordCooldowns.get(magicWord);
                // Assume 30 second cooldown if not specified
                long cooldownTime = 30000; 
                if (currentTime - lastUse < cooldownTime) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public void setCooldown(Player player, String magicWord) {
        UUID playerId = player.getUniqueId();
        long currentTime = System.currentTimeMillis();
        
        // Set global cooldown
        globalCooldowns.put(playerId, currentTime);
        
        // Set specific magic word cooldown
        playerCooldowns.computeIfAbsent(playerId, k -> new HashMap<>()).put(magicWord, currentTime);
    }
    
    public long getRemainingCooldown(Player player, String magicWord) {
        UUID playerId = player.getUniqueId();
        long currentTime = System.currentTimeMillis();
        
        // Check global cooldown first
        if (globalCooldowns.containsKey(playerId)) {
            long lastUse = globalCooldowns.get(playerId);
            int globalCooldown = plugin.getConfigManager().getGlobalCooldown() * 1000;
            long remaining = (lastUse + globalCooldown) - currentTime;
            if (remaining > 0) {
                return remaining / 1000; // Return in seconds
            }
        }
        
        // Check specific cooldown
        if (playerCooldowns.containsKey(playerId)) {
            Map<String, Long> wordCooldowns = playerCooldowns.get(playerId);
            if (wordCooldowns.containsKey(magicWord)) {
                long lastUse = wordCooldowns.get(magicWord);
                long cooldownTime = 30000; // Default 30 seconds
                long remaining = (lastUse + cooldownTime) - currentTime;
                if (remaining > 0) {
                    return remaining / 1000;
                }
            }
        }
        
        return 0;
    }
    
    public void clearCooldowns(Player player) {
        UUID playerId = player.getUniqueId();
        playerCooldowns.remove(playerId);
        globalCooldowns.remove(playerId);
    }
}