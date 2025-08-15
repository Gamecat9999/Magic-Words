# 🪄 MagicWords Plugin

**MagicWords** transforms chat into spellcasting — no commands, no wands, just pure spoken sorcery. With 34 unique incantations, players summon storms, heal wounds, teleport, and conjure delight straight from chat.

Perfect for RP servers, creative chaos, or surprise admin events.

---

## ✨ Features

- 🎤 Cast spells by typing magic phrases in chat  
- ⚡ 34 customizable incantations with unique effects  
- 📜 Supports PotionEffects, particles, entities, weather, and more  
- 🪶 Lightweight & modular — ideal for immersive servers  
- 🛠 Easily expand or modify via `config.yml`

---

## 🧪 Spell List

### 📍 Movement & Travel
- `"teleport home"` — Teleport to spawn
- `"fly me to the moon"` — Temporary flight
- `"build me a bridge"` — Create temporary bridge

### 💨 Speed & Mobility
- `"speed of wind"` — Move faster
- `"freeze in place"` — Create ice blocks
- `"rainbow bridge"` — Summon a colored pathway

### 🌩️ Weather & Environment
- `"thunder and lightning"` — Summon a storm  
- `"bring the rain"` — Trigger rain  
- `"embrace the darkness"` — Set time to night

### 🐔 Entity Summons
- `"chicken army"` — Spawn friendly chickens  
- `"butterfly swarm"` — Colorful particle burst

### 💎 Utility & Tools
- `"treasure hunter"` — Reveal nearby ores  
- `"light my way"` — Surround player with torches  
- `"mend my tools"` — Repair held item

### 🛡️ Buffs & Protection
- `"shield of light"` — Grants resistance  
- `"phoenix rebirth"` — Prevent next death  
- `"cleanse my soul"` — Remove bad effects  
- `"divine intervention"` — Heal + emergency teleport

### ❤️ Healing & Nourishment
- `"heal my wounds"` — Restore health  
- `"feed my hunger"` — Restore food bar  

### 🔥 Attack & Mischief
- `"ignite my enemies"` — Fire around player  
- `"explosion of colors"` — Fireworks burst  
- `"abracadabra"` — Random magical effect  
- `"vanish into shadows"` — Become invisible  
- `"big boom"` — Large explosion  
- `"lightning strike"` — Lightning at target  
- `"kaboom"` — Another explosive effect  

### 🌀 Other Surprises
- `"hocus pocus"` — Random funny effect  
- `"summon banana"` — Spawn item  
- `"confetti mode"` — Burst of confetti particles  
- `"turn to stone"` — Stun or freeze entity  
- `"wither away"` — Applies Wither effect  
- `"grow a tree"` — Instantly create tree nearby  
- `"bounce mode"` — Players bounce on impact  

---

## 🧱 Installation

1. Drop the `.jar` into your server's `/plugins` folder  
2. Restart server  
3. Speak magic in chat!

---

## 🔧 Configuration

Modify or add incantations via `config.yml`:
```yaml
freeze in place:
  type: BLOCK
  effect: ICE
  radius: 3
