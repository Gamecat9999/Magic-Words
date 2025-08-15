package com.magicwords.effects;

import com.magicwords.MagicWordsPlugin;
import com.magicwords.models.MagicWord;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class EffectManager {
    
    private final MagicWordsPlugin plugin;
    private final Random random;
    
    public EffectManager(MagicWordsPlugin plugin) {
        this.plugin = plugin;
        this.random = new Random();
    }
    
    public void executeEffect(Player player, MagicWord magicWord) {
        String effectName = magicWord.getEffect();
        Location location = player.getLocation();
        
        // Play sound if enabled
        if (plugin.getConfigManager().shouldPlaySounds()) {
            player.playSound(location, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
        }
        
        // Show particles if enabled
        if (plugin.getConfigManager().shouldShowParticles()) {
            spawnMagicParticles(location);
        }
        
        // Execute the specific effect
        switch (effectName.toUpperCase()) {
            case "FLY":
                grantFlight(player);
                break;
            case "TELEPORT_HOME":
                teleportHome(player);
                break;
            case "SPEED_BOOST":
                grantSpeedBoost(player);
                break;
            case "INVISIBILITY":
                grantInvisibility(player);
                break;
            case "HEAL":
                healPlayer(player);
                break;
            case "FEED":
                feedPlayer(player);
                break;
            case "REPAIR":
                repairItem(player);
                break;
            case "CURE_EFFECTS":
                cureNegativeEffects(player);
                break;
            case "RAIN":
                changeWeather(player.getWorld(), WeatherType.DOWNFALL);
                break;
            case "CLEAR_WEATHER":
                changeWeather(player.getWorld(), WeatherType.CLEAR);
                break;
            case "STORM":
                createStorm(player.getWorld());
                break;
            case "DAY":
                setTime(player.getWorld(), 1000);
                break;
            case "NIGHT":
                setTime(player.getWorld(), 13000);
                break;
            case "FIREWORKS":
                createFireworks(location);
                break;
            case "RAINBOW_BLOCKS":
                createRainbowPath(player);
                break;
            case "SPAWN_BUTTERFLIES":
                createButterflyEffect(location);
                break;
            case "FLOWER_TRAIL":
                createFlowerTrail(player);
                break;
            case "SPAWN_CHICKENS":
                spawnAnimals(location, EntityType.CHICKEN, 5);
                break;
            case "SPAWN_PIGS":
                spawnAnimals(location, EntityType.PIG, 3);
                break;
            case "RESISTANCE":
                grantResistance(player);
                break;
            case "STRENGTH":
                grantStrength(player);
                break;
            case "FIRE_BLAST":
                createFireBlast(location);
                break;
            case "ICE_BLAST":
                createIceBlast(location);
                break;
            case "LIGHT_SOURCE":
                placeTorches(location);
                break;
            case "BRIDGE":
                createBridge(player);
                break;
            case "CLEAR_PATH":
                clearPath(player);
                break;
            case "FIND_ORES":
                highlightOres(player);
                break;
            case "RESURRECTION":
                grantResurrection(player);
                break;
            case "PLAYER_DISGUISE":
                disguisePlayer(player);
                break;
            case "RESTORE_INVENTORY":
                restoreInventory(player);
                break;
            case "EMERGENCY_HEAL":
                emergencyHeal(player);
                break;
            case "RANDOM_EFFECT":
                executeRandomEffect(player);
                break;
            case "SWAP_INVENTORY":
                shuffleInventory(player);
                break;
            case "LEVITATE_BLOCKS":
                levitateBlocks(location);
                break;
            default:
                player.sendMessage(ChatColor.RED + "✨ Unknown magic effect: " + effectName);
        }
        
        player.sendMessage(ChatColor.GREEN + "✨ " + magicWord.getDescription() + "!");
    }
    
    private void spawnMagicParticles(Location location) {
        World world = location.getWorld();
        if (world != null) {
            world.spawnParticle(Particle.SPELL_WITCH, location.clone().add(0, 1, 0), 20, 0.5, 0.5, 0.5, 0.1);
            world.spawnParticle(Particle.ENCHANTMENT_TABLE, location.clone().add(0, 1, 0), 10, 1, 1, 1, 0.1);
        }
    }
    
    private void grantFlight(Player player) {
        player.setAllowFlight(true);
        player.setFlying(true);
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            if (player.isOnline() && !player.isOp()) {
                player.setAllowFlight(false);
                player.setFlying(false);
                player.sendMessage(ChatColor.YELLOW + "✨ Your flight magic has worn off!");
            }
        }, 1200L); // 60 seconds
    }
    
    private void teleportHome(Player player) {
        Location spawn = player.getWorld().getSpawnLocation();
        player.teleport(spawn);
        player.getWorld().spawnParticle(Particle.PORTAL, player.getLocation(), 50, 1, 1, 1, 0.1);
    }
    
    private void grantSpeedBoost(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 1200, 2));
        player.addPotionEffect(new PotionEffect(PotionEffectType.JUMP, 1200, 1));
    }
    
    private void grantInvisibility(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 600, 0));
    }
    
    private void healPlayer(Player player) {
        player.setHealth(20.0);
        player.getWorld().spawnParticle(Particle.HEART, player.getLocation().add(0, 2, 0), 10, 0.5, 0.5, 0.5, 0.1);
    }
    
    private void feedPlayer(Player player) {
        player.setFoodLevel(20);
        player.setSaturation(20.0f);
    }
    
    private void repairItem(Player player) {
        ItemStack item = player.getInventory().getItemInMainHand();
        if (item != null && item.getType().getMaxDurability() > 0) {
            item.setDurability((short) 0);
            player.sendMessage(ChatColor.GREEN + "✨ Your " + item.getType().name().toLowerCase() + " has been repaired!");
        }
    }
    
    private void cureNegativeEffects(Player player) {
        for (PotionEffect effect : player.getActivePotionEffects()) {
            PotionEffectType type = effect.getType();
            if (type.equals(PotionEffectType.POISON) || type.equals(PotionEffectType.WITHER) || 
                type.equals(PotionEffectType.BLINDNESS) || type.equals(PotionEffectType.CONFUSION) ||
                type.equals(PotionEffectType.WEAKNESS) || type.equals(PotionEffectType.SLOW)) {
                player.removePotionEffect(type);
            }
        }
    }
    
    private void changeWeather(World world, WeatherType weather) {
        if (weather == WeatherType.CLEAR) {
            world.setStorm(false);
            world.setThundering(false);
        } else {
            world.setStorm(true);
        }
    }
    
    private void createStorm(World world) {
        world.setStorm(true);
        world.setThundering(true);
        world.setWeatherDuration(6000);
    }
    
    private void setTime(World world, long time) {
        world.setTime(time);
    }
    
    private void createFireworks(Location location) {
        for (int i = 0; i < 3; i++) {
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                Firework firework = (Firework) location.getWorld().spawnEntity(
                    location.clone().add(random.nextInt(10) - 5, 0, random.nextInt(10) - 5), 
                    EntityType.FIREWORK
                );
                FireworkMeta meta = firework.getFireworkMeta();
                FireworkEffect effect = FireworkEffect.builder()
                    .withColor(Color.fromRGB(random.nextInt(255), random.nextInt(255), random.nextInt(255)))
                    .with(FireworkEffect.Type.BALL_LARGE)
                    .withTrail()
                    .withFlicker()
                    .build();
                meta.addEffect(effect);
                meta.setPower(1);
                firework.setFireworkMeta(meta);
            }, i * 10L);
        }
    }
    
    private void createRainbowPath(Player player) {
        Location start = player.getLocation();
        World world = start.getWorld();
        List<Material> colors = Arrays.asList(
            Material.RED_WOOL, Material.ORANGE_WOOL, Material.YELLOW_WOOL,
            Material.LIME_WOOL, Material.BLUE_WOOL, Material.PURPLE_WOOL
        );
        
        for (int i = 0; i < 10; i++) {
            Location blockLoc = start.clone().add(i, -1, 0);
            Block block = world.getBlockAt(blockLoc);
            Material originalType = block.getType();
            block.setType(colors.get(i % colors.size()));
            
            // Remove after 30 seconds
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                if (block.getType() != originalType) {
                    block.setType(originalType);
                }
            }, 600L);
        }
    }
    
    private void createButterflyEffect(Location location) {
        World world = location.getWorld();
        for (int i = 0; i < 50; i++) {
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                Location particleLoc = location.clone().add(
                    random.nextGaussian() * 3,
                    random.nextDouble() * 3 + 1,
                    random.nextGaussian() * 3
                );
                world.spawnParticle(Particle.REDSTONE, particleLoc, 1, 
                    new Particle.DustOptions(Color.fromRGB(random.nextInt(255), random.nextInt(255), random.nextInt(255)), 1.0f));
            }, i);
        }
    }
    
    private void createFlowerTrail(Player player) {
        List<Material> flowers = Arrays.asList(
            Material.DANDELION, Material.POPPY, Material.BLUE_ORCHID,
            Material.ALLIUM, Material.AZURE_BLUET, Material.RED_TULIP
        );
        
        // Schedule flower placement for 30 seconds
        plugin.getServer().getScheduler().runTaskTimer(plugin, new Runnable() {
            private int count = 0;
            
            @Override
            public void run() {
                if (count++ > 30 || !player.isOnline()) {
                    return;
                }
                
                Location loc = player.getLocation().clone().add(0, -1, 0);
                if (loc.getBlock().getType() == Material.GRASS_BLOCK || loc.getBlock().getType() == Material.DIRT) {
                    Block flowerBlock = loc.getBlock().getRelative(0, 1, 0);
                    if (flowerBlock.getType() == Material.AIR) {
                        flowerBlock.setType(flowers.get(random.nextInt(flowers.size())));
                    }
                }
            }
        }, 0L, 20L);
    }
    
    private void spawnAnimals(Location location, EntityType type, int count) {
        World world = location.getWorld();
        for (int i = 0; i < count; i++) {
            Location spawnLoc = location.clone().add(
                random.nextInt(6) - 3, 
                0, 
                random.nextInt(6) - 3
            );
            world.spawnEntity(spawnLoc, type);
        }
    }
    
    private void grantResistance(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 1200, 1));
        player.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 1200, 0));
    }
    
    private void grantStrength(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, 1200, 1));
    }
    
    private void createFireBlast(Location center) {
        World world = center.getWorld();
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (Math.abs(x) + Math.abs(z) <= 2) {
                    Block block = world.getBlockAt(center.clone().add(x, 0, z));
                    if (block.getType() == Material.AIR) {
                        block.setType(Material.FIRE);
                        
                        // Remove fire after 10 seconds
                        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                            if (block.getType() == Material.FIRE) {
                                block.setType(Material.AIR);
                            }
                        }, 200L);
                    }
                }
            }
        }
    }
    
    private void createIceBlast(Location center) {
        World world = center.getWorld();
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (Math.abs(x) + Math.abs(z) <= 2) {
                    Block block = world.getBlockAt(center.clone().add(x, 0, z));
                    if (block.getType() == Material.AIR || block.getType() == Material.WATER) {
                        Material originalType = block.getType();
                        block.setType(Material.ICE);
                        
                        // Restore after 15 seconds
                        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                            if (block.getType() == Material.ICE) {
                                block.setType(originalType);
                            }
                        }, 300L);
                    }
                }
            }
        }
    }
    
    private void placeTorches(Location center) {
        World world = center.getWorld();
        int[][] positions = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}, {2, 2}, {-2, -2}, {2, -2}, {-2, 2}};
        
        for (int[] pos : positions) {
            Block block = world.getBlockAt(center.clone().add(pos[0], 0, pos[1]));
            if (block.getType() == Material.AIR) {
                block.setType(Material.TORCH);
            }
        }
    }
    
    private void createBridge(Player player) {
        Location start = player.getLocation().clone().add(0, -1, 0);
        org.bukkit.util.Vector direction = player.getLocation().getDirection().normalize();
        
        for (int i = 1; i <= 10; i++) {
            Location bridgeLoc = start.clone().add(direction.clone().multiply(i));
            Block block = bridgeLoc.getBlock();
            if (block.getType() == Material.AIR || block.getType() == Material.WATER) {
                Material originalType = block.getType();
                block.setType(Material.COBBLESTONE);
                
                // Remove after 60 seconds
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                    if (block.getType() == Material.COBBLESTONE) {
                        block.setType(originalType);
                    }
                }, 1200L);
            }
        }
    }
    
    private void clearPath(Player player) {
        Location start = player.getLocation();
        org.bukkit.util.Vector direction = player.getLocation().getDirection().normalize();
        
        for (int i = 1; i <= 5; i++) {
            for (int y = 0; y < 3; y++) {
                Location clearLoc = start.clone().add(direction.clone().multiply(i)).add(0, y, 0);
                Block block = clearLoc.getBlock();
                if (block.getType() != Material.AIR && !block.getType().toString().contains("ORE")) {
                    block.setType(Material.AIR);
                }
            }
        }
    }
    
    private void highlightOres(Player player) {
        Location center = player.getLocation();
        World world = center.getWorld();
        
        for (int x = -10; x <= 10; x++) {
            for (int y = -5; y <= 5; y++) {
                for (int z = -10; z <= 10; z++) {
                    Block block = world.getBlockAt(center.clone().add(x, y, z));
                    if (block.getType().toString().contains("ORE")) {
                        Location oreLoc = block.getLocation().clone().add(0.5, 0.5, 0.5);
                        world.spawnParticle(Particle.VILLAGER_HAPPY, oreLoc, 5, 0.3, 0.3, 0.3, 0.1);
                    }
                }
            }
        }
    }
    
    // Additional complex effects
    private void grantResurrection(Player player) {
        player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 6000, 4));
        player.sendMessage(ChatColor.GOLD + "✨ You are protected by phoenix magic!");
    }
    
    private void disguisePlayer(Player player) {
        // Simple name change effect
        player.setDisplayName(ChatColor.MAGIC + "???" + ChatColor.RESET);
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            player.setDisplayName(player.getName());
        }, 1200L);
    }
    
    private void restoreInventory(Player player) {
        // This would need more complex implementation with inventory storage
        player.sendMessage(ChatColor.BLUE + "✨ Ancient magic flows through you...");
    }
    
    private void emergencyHeal(Player player) {
        player.setHealth(20.0);
        player.setFoodLevel(20);
        player.setSaturation(20.0f);
        player.setFireTicks(0);
        cureNegativeEffects(player);
        teleportHome(player);
    }
    
    private void executeRandomEffect(Player player) {
        String[] randomEffects = {"FIREWORKS", "HEAL", "SPEED_BOOST", "FLOWER_TRAIL", "SPAWN_CHICKENS"};
        String randomEffect = randomEffects[random.nextInt(randomEffects.length)];
        MagicWord tempWord = new MagicWord("random", randomEffect, "magicwords.fun", 0, "Random magical effect");
        executeEffect(player, tempWord);
    }
    
    private void shuffleInventory(Player player) {
        ItemStack[] contents = player.getInventory().getContents();
        for (int i = 0; i < contents.length; i++) {
            int randomIndex = random.nextInt(contents.length);
            ItemStack temp = contents[i];
            contents[i] = contents[randomIndex];
            contents[randomIndex] = temp;
        }
        player.getInventory().setContents(contents);
    }
    
    private void levitateBlocks(Location center) {
        World world = center.getWorld();
        for (int x = -3; x <= 3; x++) {
            for (int z = -3; z <= 3; z++) {
                Block block = world.getBlockAt(center.clone().add(x, 0, z));
                if (block.getType() != Material.AIR && !block.getType().toString().contains("ORE")) {
                    // Create floating effect with particles
                    world.spawnParticle(Particle.SPELL_WITCH, block.getLocation().clone().add(0.5, 1, 0.5), 10, 0.3, 0.3, 0.3, 0.1);
                }
            }
        }
    }
}