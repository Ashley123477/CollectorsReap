# Changelog
## Port to Minecraft 26.1.2 (26.1.2-1.5.7)
- Ported Collector's Reap to Minecraft 26.1.2 and NeoForge 26.1.2. The content is the same as 1.21.1-1.5.7.
- Blueprint is no longer required. It has no 26.1 build, so the lucuma wood set (signs, hanging signs, chests, trapped chests, boats, chest boats, beehive, chiseled bookshelf, leaf pile and stripping) now runs on the mod's own code.
- Some ids changed because of this. Existing worlds are converted when Blueprint is not installed:
  - Lucuma chests and trapped chests now use the block entities `collectorsreap:chest` and `collectorsreap:trapped_chest` (were `blueprint:chest` and `blueprint:trapped_chest`).
  - Lucuma signs, hanging signs, beehives and chiseled bookshelves now use the vanilla block entities (were `blueprint:sign`, `blueprint:hanging_sign`, `blueprint:beehive` and `blueprint:chiseled_bookshelf`).
  - Lucuma boats and chest boats are now the entities `collectorsreap:lucuma_boat` and `collectorsreap:lucuma_chest_boat` (were `blueprint:boat` and `blueprint:chest_boat`).
  - Sign text saved by Blueprint signs in 1.21.1 is converted to the new text format when the chunk loads.
- Integrations that need code from mods without a 26.1 build are off for now: Boatload (furnace and large lucuma boats are placeholders), Neapolitan (ice cream sound, milkshake cauldrons, effects), Woodworks and Brewin' and Chewin' (drinks are placeholders). Their recipes and tags stay and load once those mods update.
- Extra chest, archaeology and fishing loot is now added on top of the normal loot instead of replacing one of its rolls. The chances are about the same as before.
- Wandering trader trades are now data driven. The config options still apply and are checked when the data pack loads.
- Tag changes: lucuma tall plants are in `minecraft:flowers` (`minecraft:tall_flowers` no longer exists), and mushroom soil uses `#minecraft:overrides_mushroom_light_requirement`.
- Spawn eggs now have their own textures, made from their old colours.
- Cooking pot recipe unlock advancements moved from `advancement/recipes/food/food/` to `advancement/recipes/food/`, and crab noodles now has one.
- Nether's Delight compat needs Nether's Delight 4.0 or newer, and the raw strider entry now points at its `nethersdelight:raw_strider` item tag.
### Requirements
- NeoForge 26.1.2.130+
- Farmer's Delight 26.1.2-1.3.4+
- Java 25
## Bug fixes — 1.21.1-1.5.7
- Fixed the access transformer not being applied outside the development environment.
- Chieftain Crabs now attack when angered, stay angry after a world reload, and count as arthropods for Bane of Arthropods.
- Bucketed Chieftain Crabs and Clams now keep their name and other details when released.
- Urchin Darts now deal their intended damage.
- Shimmering Pearls now teleport the thrower when they hit a mob.
- Corrosion now damages weapons and tridents according to its level, and fully corroded tridents break properly.
- Limbo Brew now keeps infinite effects infinite and keeps each effect's icon and particle settings.
- Budding Dragon Fruit now grows into a Dragon Fruit vine reliably.
- Tall bushes no longer leave a floating or orphaned half when stunted with an axe or when the top is broken.
- Portobello mushrooms and colonies now follow soil placement rules correctly.
- Effect candle cakes now break when the block beneath them is removed.
- All Urchin Test blocks now share the same hardness and blast resistance.
- Lucuma cabinets, ladders, bookshelves and boards work as furnace fuel again.
- Optional-mod recipes are now skipped instead of erroring when another mod changes its recipe conditions.
- Lucuma Furnace Boats and Large Lucuma Boats are now hidden when Boatload is not installed.
- Fixed client-only data generation code being registered on dedicated servers.
- Miner's Delight now loads before Collector's Reap when installed.
### Requirements
- NeoForge 21.1.257+
- Farmer’s Delight 1.3.4+
- Blueprint 8.2.0+
- Java 21
### Known limitations
- Legacy Nirvana enhanced-gummy and fish-roe mechanics are not implemented.
- Farmer’s Respite, Nirvana, Let Fish Love, and Let More Fish Love integrations are unverified.
- Forge 1.20.1 world migration is not guaranteed.
## Initial unofficial NeoForge release — 1.21.1-1.5.6
- Ported Collector’s Reap to Minecraft 1.21.1 and NeoForge.
- Updated item data, entity buckets, recipes, loot tables, world generation, and event handling.
- Migrated resources and common tags to Minecraft 1.21 conventions.
- Updated compatibility data for Brewin’ and Chewin’, Create, Woodworks, Botany Pots, and Miner’s Delight.
- Updated food and ingredient tags for Farmer’s Delight and supported addons.
- Preserved the original MIT license and credits.
### Requirements
- NeoForge 21.1.257+
- Farmer’s Delight 1.3.4+
- Blueprint 8.2.0+
- Java 21
### Known limitations
- Legacy Nirvana enhanced-gummy and fish-roe mechanics are not implemented.
- Farmer’s Respite, Nirvana, Let Fish Love, and Let More Fish Love integrations are unverified.
- Forge 1.20.1 world migration is not guaranteed.

## Original Collector's Reap history (Forge, 1.20.1 and older)

# 1.5.6

### Updates
- Added compat between [Just Enough Breeding](https://www.curseforge.com/minecraft/mc-mods/justenoughbreeding) and [Let Fish Love](https://www.curseforge.com/minecraft/mc-mods/let-fish-love)


# 1.5.5

### Updates
- Added Straw Brush
- Added Lucuma Cannoli
- Shrunk bounding box for early stages of Sniffer plants
- Dragon Bushes can now be collected with Shears or Silk Touch
	- Otherwise, they now drop Pink Dragon Fruit instead of Dragon Fruit Seeds
- Lime Bush patches are now a bit more common in Flower Forests

### Fixes
- Added back missing [Jade](https://www.curseforge.com/minecraft/mc-mods/jade) support for fruit bush growth

### Translations
- Updated ru_ru (merged [#67](https://github.com/brnbrd/CollectorsReap/pull/67))


# 1.5.4

### Updates
- Added Prawn Spread
- Added Carbonara Pasta
- Added Stuffed Pasta Shells
- Added Bullet Pepper Popper (for [My Nether's Delight](https://www.curseforge.com/minecraft/mc-mods/my-nethers-delight))
- Added Cannoli
- Added Coffee Cannoli (for [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite))
- Added Chocolate Cannoli (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Mint Cannoli (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Strawberry Cannoli (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Vanilla Cannoli (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Spicy Grenadine Jelly now provides Pungent for 1:00
- Vanilla Gummy now provides Vanilla Scent for 0:20
- Added Mob Effect tag `collectorsreap:unobtainable_from_panettone`
- Added config variable `panettone_duration` to define the length of Panettone's effect
- Added Panettone backup recipes for when `forge:cooked_nuts` or `forge:nuts` tags are empty
- Urchin Dart now applies Poison II for 0:08 (was 0:05)
- Urchin Dart now does 1.5 base damage (was 2)

### Fixes
- Fixed Heaven's Cream recipe using an empty tag for Glow Berries


# 1.5.3

### Fixes
- Fixed Panettone effect applying to all foods


# 1.5.2

### Updates
- Added Panettone

### Fixes
- Fixed Sniffer plants not being plantable on all types of Farmland


# 1.5.1

### Updates
- Added new Sniffer plants:
  - Damselflower
  - Moontear
  - Skull Lily
  - Bulbous Rose
  - Heartpetals
- Changed Rarity tooltip of Gilded Lucuma to Rare
- Added translations for item tags

### Fixes
- Added some missing block tags
- Fixed count on some block loot tables


# 1.5

### Updates
- [Blueprint](https://www.curseforge.com/minecraft/mc-mods/blueprint) 7.1.3+ is now a required dependency
- Added Rebound effect
  - Provides a chance to recover health when taking damage
- Added Lucuma woodset and fruit
  - Sapling can be found in Ancient City chests or received in trade from a Wandering Trader
  - Lucuma Boat with Furnace and Large Lucuma Boat are available with [Boatload](https://www.curseforge.com/minecraft/mc-mods/boatload)
- Added Lucuma Gummy
- Added Gilded Lucuma
- Added Lucuma Bread
- Added Lucuma Pudding
- Added Lucuma Gazpacho
- Added Lucuma Cake
- Added Lucuma Ice Cream, Block, and Milkshake (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Sunny Ice Cream (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Heaven's Cream (for [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin))
- Added Vernal Purge (for [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite))
  - Clears harmful effects
- Added Limbo Brew (for [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite))
  - Extends beneficial effects
- Added Sweet Recovery (for [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite))
- Added Wild Rice Soup Cup (for [Miner's Delight +](https://www.curseforge.com/minecraft/mc-mods/miners-delight-plus))
- Added Dragon Stew Cup (for [Miner's Delight +](https://www.curseforge.com/minecraft/mc-mods/miners-delight-plus))
- Added Lucuma Gazpacho Cup (for [Miner's Delight +](https://www.curseforge.com/minecraft/mc-mods/miners-delight-plus))
- Added Clam and Meatball Stew Cup (for [Miner's Delight +](https://www.curseforge.com/minecraft/mc-mods/miners-delight-plus))
- Added Prawn Stew Cup (for [Miner's Delight +](https://www.curseforge.com/minecraft/mc-mods/miners-delight-plus))
- Added Platinum Bass Stew Cup (for [Miner's Delight +](https://www.curseforge.com/minecraft/mc-mods/miners-delight-plus))
- Added Carrot Gummy
- Added Prickly Pear Gummy (for [Smidgeon o' Bliss REMASTERED](https://www.curseforge.com/minecraft/mc-mods/smidgeon-o-bliss-remastered))
- Added Peanut Gummy (for [Smidgeon o' Bliss REMASTERED](https://www.curseforge.com/minecraft/mc-mods/smidgeon-o-bliss-remastered))
- Added Asparagus Aspic (for [Smidgeon o' Bliss REMASTERED](https://www.curseforge.com/minecraft/mc-mods/smidgeon-o-bliss-remastered))
- Added Wild Berry Gummy (for [Windswept!](https://www.curseforge.com/minecraft/mc-mods/windsweptmod))
- Added Bullet Pepper Gummy (for [My Nether's Delight](https://www.curseforge.com/minecraft/mc-mods/my-nethers-delight))
- Added Hemp Gummy (for [Nirvana](https://www.curseforge.com/minecraft/mc-mods/nirvana))
- Lunar Pearls can now be found in shipwreck and buried treasure chests
- Strawberry Jam Bun now provides 8 nutrition and Instant Health
  - Can now be crafted using Strawberry Jam from [Smidgeon o' Bliss REMASTERED](https://www.curseforge.com/minecraft/mc-mods/smidgeon-o-bliss-remastered)
- Added a backup recipe for Reanimator's Garden, not requiring ingredients from [Atmospheric](https://www.curseforge.com/minecraft/mc-mods/atmospheric)
- Renamed `Veggie Wrap` to `Portobello Wrap` in English translations
- Moved all items to a Collector's Reap creative tab

### Fixes
- Fixed some gummy recipes using outdated tags
- Fixed some items not being always edible
- Fixed Pearl trim material not displaying properly with some templates


# 1.4.1

### Fixes
- Fixed startup crash without [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin)
- Tropical Shaved Ice is no longer enabled without [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan)
- Dragon's Passion is no longer enabled without [Atmospheric](https://www.curseforge.com/minecraft/mc-mods/atmospheric)


# 1.4

### Updates
- Added Surge effect
  - Increases melee damage; gaining amplifier with successful strikes
  - Resets upon landing a hit at maximum amplifier
- Added Pink Dragon Fruit
  - Dragon Bush can be found in the Badlands biome
- Added Pink Dragon Fruit Gummy
- Added Pink Dragon Fruit Cake
- Added Dried Pink Dragon Fruit
- Added Pink Noodles
- Added Dragon Stew
- Added Tropical Shaved Ice
- Added Dragon's Passion
- Added Pink Dragon Fruit Ice Cream and Block (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Pink Dragon Fruit Milkshake (for [Neapolitan](https://www.curseforge.com/minecraft/mc-mods/neapolitan))
- Added Deific Blood (for [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin))
- Added Hermit's Sour (for [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin))
- Added Rosé Moon (for [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin))
- Added Reanimator's Garden (for [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin) and [Atmospheric](https://www.curseforge.com/minecraft/mc-mods/atmospheric))
- Added Cream Cheese
- All Limeade variants can now be brewed in a Kettle with [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite)
  - Limeade can now be strengthened by adding Honey
- Lime Green Tea is now brewed from Green Tea with [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite)
- Pomegranate Black Tea is now brewed from Black Tea with [Farmer's Respite](https://www.curseforge.com/minecraft/mc-mods/farmers-respite)
- Clam Chowder now provides Comfort for 3:00
- Lime Gummy now provides Corrosion for 0:10
- Pomegranate Gummy now provides Volatility for 0:10
- Apple Gummy now provides Comfort for 0:45
- Vanilla Gummy now provides Vanilla Scent for 0:10
- Glow Berry Gummy will now provide Tracer III in presence of [Cosmopolitan](https://www.curseforge.com/minecraft/mc-mods/cosmopolitan)
- Urchin Dart can be crafted using `forge:nuggets/copper`
- Powder Cannon from [My Nether's Delight](https://www.curseforge.com/minecraft/mc-mods/my-nethers-delight) can be used as an Urchin Dart shooter
- Added more Coaster item models for [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin)

### Fixes
- Some items that previously didn't display effects in their tooltip now do
- Fixed Key Lime Pie texture alignment


## 1.3.4

### Updates
- Added ability to breed Platinum Bass for Platinum Bass Roe
  - [Let Fish Love](https://www.curseforge.com/minecraft/mc-mods/let-fish-love) must be installed
  - `Raw Tiger Prawn` is the breeding item
- Added ability to breed Tiger Prawn for Tiger Prawn Roe
  - [Let Fish Love](https://www.curseforge.com/minecraft/mc-mods/let-fish-love) must be installed
  - `Seagrass` is the breeding item
- Added models for some items when placed on Coasters from [Brewin' and Chewin'](https://www.curseforge.com/minecraft/mc-mods/brewin-and-chewin)
- Added support for growing crops in [Botany Pots](https://www.curseforge.com/minecraft/mc-mods/botany-pots)
- Stew/Soup recipes have been modified to have a maximum of four ingredients
- Pearly Claw now only provides block reach
- Gummies now display effects in their tooltip

### Fixes
- Many updates to spawn rates and conditions
- Fixed pearl armor trim using incorrect item
- Updated accuracy of hitboxes for all mobs