package com.magicwords.managers;

import com.magicwords.MagicWordsPlugin;
import com.magicwords.models.MagicWord;
import org.bukkit.configuration.ConfigurationSection;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    
    private final MagicWordsPlugin plugin;
    private final Map<String, MagicWord> magicWords;
    
    public ConfigManager(MagicWordsPlugin plugin) {
        this.plugin = plugin;
        this.magicWords = new HashMap<>();
        loadConfig();
    }
    
    public void loadConfig() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        loadMagicWords();
    }
    
    private void loadMagicWords() {
        magicWords.clear();
        ConfigurationSection wordsSection = plugin.getConfig().getConfigurationSection("magic-words");
        
        if (wordsSection != null) {
            for (String word : wordsSection.getKeys(false)) {
                ConfigurationSection wordSection = wordsSection.getConfigurationSection(word);
                if (wordSection != null) {
                    MagicWord magicWord = new MagicWord(
                        word,
                        wordSection.getString("effect"),
                        wordSection.getString("permission", "magicwords.use"),
                        wordSection.getInt("cooldown", 0),
                        wordSection.getString("description", "A magical effect")
                    );
                    magicWords.put(word.toLowerCase(), magicWord);
                }
            }
        }
    }
    
    public Map<String, MagicWord> getMagicWords() {
        return magicWords;
    }
    
    public MagicWord getMagicWord(String word) {
        return magicWords.get(word.toLowerCase());
    }
    
    public boolean containsMagicWord(String message) {
        String lowerMessage = message.toLowerCase();
        for (String word : magicWords.keySet()) {
            if (lowerMessage.contains(word)) {
                return true;
            }
        }
        return false;
    }
    
    public MagicWord findMagicWord(String message) {
        String lowerMessage = message.toLowerCase();
        for (String word : magicWords.keySet()) {
            if (lowerMessage.contains(word)) {
                return magicWords.get(word);
            }
        }
        return null;
    }
    
    public int getMagicWordsCount() {
        return magicWords.size();
    }
    
    public int getGlobalCooldown() {
        return plugin.getConfig().getInt("cooldown", 3);
    }
    
    public boolean shouldAnnounceUsage() {
        return plugin.getConfig().getBoolean("announce-usage", true);
    }
    
    public boolean shouldShowParticles() {
        return plugin.getConfig().getBoolean("show-particles", true);
    }
    
    public boolean shouldPlaySounds() {
        return plugin.getConfig().getBoolean("play-sounds", true);
    }
}