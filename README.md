# 🧙‍♂️ MagicWords Plugin

A magical Minecraft plugin that detects magic words in chat and triggers spectacular effects!

## ✨ Features

- **30+ Magic Words** with unique effects
- **Configurable cooldowns** and permissions
- **Beautiful particle effects** and sounds
- **Multiple categories** of magic (Movement, Weather, Fun, Combat, Utility)
- **Permission-based access** control
- **Easter eggs** and secret magic words!

## 🎯 Magic Categories

### 🏃 Movement Magic
- `fly me to the moon` - Grants temporary flight
- `teleport home` - Teleports to spawn
- `speed of wind` - Increases movement speed
- `vanish into shadows` - Become invisible

### ⚡ Weather & Environment
- `bring the rain` - Makes it rain
- `clear the skies` - Clears weather
- `thunder and lightning` - Summons storms
- `let there be light` - Sets time to day
- `embrace the darkness` - Sets time to night

### 🎉 Fun & Creative Magic
- `explosion of colors` - Creates fireworks
- `rainbow bridge` - Creates colorful path
- `butterfly swarm` - Spawns magical particles
- `flower power` - Creates flower trails
- `chicken army` / `pig parade` - Spawns animals

### 🛡️ Combat & Protection
- `shield of light` - Damage resistance
- `strength of giants` - Increases damage
- `ignite my enemies` - Creates fire blast
- `freeze in place` - Creates ice blocks

### 🔧 Utility Magic
- `heal my wounds` - Restores health
- `feed my hunger` - Restores hunger
- `mend my tools` - Repairs items
- `light my way` - Places torches
- `build me a bridge` - Creates temporary bridge

### 🎭 Special Magic
- `phoenix rebirth` - Death protection
- `divine intervention` - Emergency heal + teleport
- `abracadabra` - Random effect
- `wingardium leviosa` - Levitates blocks

## 🔧 Installation

1. Download the plugin JAR file
2. Place it in your server's `plugins` folder
3. Restart your server
4. Configure permissions and magic words in `config.yml`

## 📋 Commands

- `/magicwords list` - View available magic words
- `/magicwords help` - Show help information
- `/magicwords reload` - Reload configuration (admin)
- `/magicwords clear` - Clear cooldowns (admin)

## 🔐 Permissions

```yaml
magicwords.use          # Basic magic word usage
magicwords.admin        # Admin commands
magicwords.bypass       # Bypass cooldowns
magicwords.movement     # Movement magic
magicwords.weather      # Weather magic
magicwords.fun          # Fun magic
magicwords.utility      # Utility magic
magicwords.combat       # Combat magic
magicwords.all          # Access to all magic
```

## ⚙️ Configuration

The `config.yml` file allows you to:
- Add custom magic words
- Set cooldowns per magic word
- Configure permissions
- Enable/disable particles and sounds
- Set global cooldowns

## 🎮 How to Use

Simply type magic words in chat! For example:
- Type `heal my wounds` to restore your health
- Say `fly me to the moon` to gain flight
- Whisper `vanish into shadows` to become invisible

## 🚀 Building from Source

```bash
mvn clean package
```

The compiled JAR will be in the `target` directory.

## 📝 License

This project is open source. Feel free to modify and distribute!

---

**Cast wisely, and may your magic always work! ✨**