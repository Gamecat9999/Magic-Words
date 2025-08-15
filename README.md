# 🪄 MagicWords Plugin

**MagicWords** turns chat into spellcasting. Players speak magic phrases, and the world responds — no commands, no menus, just pure spoken sorcery.

With 34 unique incantations, this plugin brings cinematic magic to Minecraft servers, perfect for roleplay, minigames, or surprise admin events.

---

## ✨ Features

- 🎤 Cast spells by typing magic phrases in chat  
- ⚡ 34 unique incantations with custom effects  
- 🧱 Supports particles, potion effects, block changes, weather, entities, and more  
- 🛠 Easily expand or modify via `config.yml`  
- 🪶 Lightweight and modular — ideal for immersive servers

---

## 🧪 Spell List

### 📍 Movement & Travel
- `teleport home` — Teleport to spawn  
- `fly me to the moon` — Temporary flight  
- `build me a bridge` — Creates a temporary bridge  
- `bounce mode` — Players bounce on impact  

### 💨 Speed & Mobility
- `speed of wind` — Increases movement speed  
- `freeze in place` — (if included in config)  
- `clear the path` — Removes blocks in front of player  

### 🌩️ Weather & Time
- `thunder and lightning` — Summons a storm  
- `bring the rain` — Starts rain  
- `clear the skies` — Clears weather  
- `embrace the darkness` — Sets time to night  
- `let there be light` — (if included in config)  

### 🐔 Entity Summons
- `chicken army` — Spawns friendly chickens  
- `butterfly swarm` — Particle burst  
- `summon banana` — Spawns item  
- `pig parade` — (if included in config)  
- `grow a tree` — Creates a tree nearby  
- `flower power` — Flowers bloom around player  

### 💎 Utility & Tools
- `treasure hunter` — Highlights nearby ores  
- `light my way` — Places torches  
- `mend my tools` — Repairs held item  

### 🛡️ Buffs & Protection
- `shield of light` — Grants resistance  
- `cleanse my soul` — Removes negative effects  
- `divine intervention` — Heal + emergency teleport  
- `heal my wounds` — Restores health  
- `feed my hunger` — Restores hunger  

### 🔥 Attack & Mischief
- `ignite my enemies` — Creates fire  
- `explosion of colors` — Fireworks burst  
- `abracadabra` — Random magical effect  
- `vanish into shadows` — Grants invisibility  
- `big boom` — Large explosion  
- `lightning strike` — Lightning at target  
- `kaboom` — Another explosive effect  
- `wither away` — Applies Wither effect  
- `turn to stone` — Stuns or freezes entity  

### 🌀 Other Surprises
- `hocus pocus` — Random funny effect  
- `confetti mode` — Particle celebration  

---

## 🧱 Installation

1. Drop the `.jar` into your server’s `/plugins` folder  
2. Restart the server  
3. Speak magic in chat!

---

## 🔧 Configuration

Customize phrases and effects via `config.yml`. Example:

```yaml
ignite my enemies:
  type: PARTICLE
  effect: FLAME
  radius: 3
