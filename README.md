# Create: Alex's Mobs

Create: Alex's Mobs is a small NeoForge addon that connects Alex's Mobs items, fluids, and mob behavior with Create automation.

The mod focuses on datapack-style recipes and compatibility polish: Create machines can process Alex's Mobs items, several mob fluids become automatable, and a few awkward JEI/generated-recipe cases are cleaned up.

## Requirements

- Minecraft 1.21.1 and Java 21
- NeoForge 21.1.219 or newer in the 21.1 series
- Create 6.0.10 for Minecraft 1.21.1
- Raguto's Alex's Mobs 1.21.1 Port (1.22.17) and its Citadel dependency
- JEI is optional, but recommended for recipe viewing

Install this mod on both the client and the server.

## Added Fluids

- Poisonous Essence, using Create's potion fluid visuals.
- Komodo Dragon Spit, using a tinted water-style fluid.
- Fish Oil, using Create's potion fluid visuals.

## Create Recipes

### Automatic Brewing

These are Create mixing recipes that are shown in Create's Automatic Brewing JEI category.

- 1000 mB regular Poison potion + Rattlesnake Rattle + heat -> 1000 mB Poisonous Essence.
- 1000 mB Poisonous Essence + Cave Centipede Leg + heat -> 1000 mB regular Poison Resistance potion.
- 1000 mB regular Poison Resistance potion + 250 mB Komodo Dragon Spit + heat -> 1000 mB long Poison Resistance potion.
- 1000 mB Lava + Bone Serpent Tooth + heat -> 1000 mB regular Lava Vision potion.

### Emptying

- Poison Bottle -> Glass Bottle + 250 mB Poisonous Essence.
- Komodo Spit item -> 250 mB Komodo Dragon Spit.
- Komodo Spit Bottle -> Glass Bottle + 1000 mB Komodo Dragon Spit.
- Fish Oil bottle -> Glass Bottle + 250 mB Fish Oil.

### Filling

- Glass Bottle + 250 mB Poisonous Essence -> Poison Bottle.
- Glass Bottle + 1000 mB Komodo Dragon Spit -> Komodo Spit Bottle.
- Glass Bottle + 250 mB Fish Oil -> Fish Oil bottle.

### Other Processing

- Blobfish compacting -> 75 mB Fish Oil.
- Fish Bones crushing or milling -> 2 Bone Meal, 25% chance for 2 extra Bone Meal, and 25% chance for White Dye.
- Animal Dictionary is available through Mechanical Crafting.

## Behavior Tweaks

- Alex's Mobs Banana works as a Create Potato Cannon projectile with 3 damage.
- Alex's Mobs Poison Bottle, Lava Bottle, Fish Oil, Komodo Spit, and Komodo Spit Bottle stand upright on Create belts.
- Lava Bottle and Fish Oil bottle can fuel Blaze Burners and return Glass Bottles.
- Create's automatic mixer recipe generation is prevented from advertising impossible recipes for the Animal Dictionary, Komodo Spit Bottle, and Fish Oil bottle.
- Crows can use Create filters in item frames above containers when deciding where to deposit items.

## Seagull Repellent Backtanks

Craft a Create Copper Backtank or Netherite Backtank with a Precision Mechanism to add seagull repellent behavior.

When a seagull successfully starts stealing food from the player, the tagged backtank consumes about 3% of its max air, plays an air burst sound, cancels that theft, and pushes nearby seagulls away. The effect has a 3 second cooldown and appears in the Create creative tab.

Hold Shift over the crafted backtank to see the extra tooltip.

## Configuration

NeoForge generates `config/cam-common.toml` after the mod starts. It includes options for:

- Enabling Create filters for crow item deposits.
- Seagull repellent range, cooldown, air cost, repel duration, and flight target distance.
- Backtank gear burst animation, initial speed multiplier, and return time.
- Lava Bottle and Fish Oil bottle Blaze Burner support and burn duration.

## Building From Source

Set `JAVA_HOME` to a JDK 21 installation, then run:

```powershell
.\gradlew.bat build
```

Gradle resolves the pinned compile dependencies. The built jar is `build/libs/cam-1.4.0-neoforge.jar`.

## Credits

This is an unofficial compatibility addon. Create and Alex's Mobs belong to their respective authors. This project references compatible runtime assets where possible and does not redistribute Create or Alex's Mobs jars.

## License

Apache-2.0
