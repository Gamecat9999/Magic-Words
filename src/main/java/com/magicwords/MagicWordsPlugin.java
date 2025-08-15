package com.magicwords;

import com.magicwords.commands.MagicWordsCommand;
import com.magicwords.effects.EffectManager;
import com.magicwords.listeners.ChatListener;
import com.magicwords.managers.ConfigManager;
import com.magicwords.managers.CooldownManager;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public class MagicWordsPlugin extends JavaPlugin {
    
    private ConfigManager configManager;
    private EffectManager effectManager;
    private CooldownManager cooldownManager;
    
    @Override
    public void onEnable() {
        getLogger().info(ChatColor.LIGHT_PURPLE + "✨ MagicWords Plugin is awakening... ✨");
        
        // Initialize managers
        configManager = new ConfigManager(this);
        cooldownManager = new CooldownManager(this);
        effectManager = new EffectManager(this);
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new ChatListener(this), this);
        
        // Register commands
        getCommand("magicwords").setExecutor(new MagicWordsCommand(this));
        
        getLogger().info(ChatColor.GREEN + "✨ MagicWords Plugin has been enchanted successfully! ✨");
        getLogger().info(ChatColor.YELLOW + "Loaded " + configManager.getMagicWordsCount() + " magic words!");
    }
    
    @Override
    public void onDisable() {
        getLogger().info(ChatColor.LIGHT_PURPLE + "✨ MagicWords Plugin is going to sleep... ✨");
    }
    
    public ConfigManager getConfigManager() {
        return configManager;
    }
    
    public EffectManager getEffectManager() {
        return effectManager;
    }
    
    public CooldownManager getCooldownManager() {
        return cooldownManager;
    }
}