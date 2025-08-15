package com.magicwords.models;

public class MagicWord {
    
    private final String word;
    private final String effect;
    private final String permission;
    private final int cooldown;
    private final String description;
    
    public MagicWord(String word, String effect, String permission, int cooldown, String description) {
        this.word = word;
        this.effect = effect;
        this.permission = permission;
        this.cooldown = cooldown;
        this.description = description;
    }
    
    public String getWord() {
        return word;
    }
    
    public String getEffect() {
        return effect;
    }
    
    public String getPermission() {
        return permission;
    }
    
    public int getCooldown() {
        return cooldown;
    }
    
    public String getDescription() {
        return description;
    }
}