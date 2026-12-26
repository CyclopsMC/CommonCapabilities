# Changelog for Minecraft 1.21.1
All notable changes to this project will be documented in this file.

<a name="1.21.1-2.12.2"></a>
## [1.21.1-2.12.2](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.12.1...1.21.1-2.12.2) - 2026-12-26 07:45:29


### Fixed
* Fix simulated crafting output of recipes that match a special recipe (#63)

<a name="1.21.1-2.12.1"></a>
## [1.21.1-2.12.1](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.12.0...1.21.1-2.12.1) - 2026-12-24 11:09:04 +0100


### Fixed
* Fix ingredient lists only keeping their first item (#60)
  Ingredient lists in recipe files, such as the wool of dyed wool recipes and
  the coal or charcoal of torches, were converted into only their first
  item, which caused issues with Integrated Crafting.

<a name="1.21.1-2.12.0"></a>
## [1.21.1-2.12.0](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.6...1.21.1-2.12.0) - 2026-12-20 16:33:39 +0100


### Added
* Add push-based storage change notifications for Integrated Storage (#54)

<a name="1.21.1-2.11.6"></a>
## [1.21.1-2.11.6](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.5...1.21.1-2.11.6) - 2026-09-11 19:10:34 +0200


### Fixed
* Fix storageExtractItem always using slow fallback (#49)
  The workaround for inventories with slots larger than a vanilla stack read
  its maximum stack size from ItemStack.EMPTY. Since the component rewrite an
  empty stack carries no MAX_STACK_SIZE component, so that reports 1 rather
  than 64.

<a name="1.21.1-2.11.5"></a>
## [1.21.1-2.11.5](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.4...1.21.1-2.11.5) - 2026-06-14 14:50:24 +0200


### Changed
* Optimize IngredientMatcherFluidStack#isEmpty method

<a name="1.21.1-2.11.4"></a>
## [1.21.1-2.11.4](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.3...1.21.1-2.11.4) - 2026-03-14 16:43:54 +0100


### Fixed
* Serialize recipe handled recipes by their id
  This significantly reduces packet sizes.
  Closes CyclopsMC/IntegratedCrafting#192

<a name="1.21.1-2.11.3"></a>
## [1.21.1-2.11.3](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.2...1.21.1-2.11.3) - 2025-12-21 16:25:29 +0100


### Added
* Add translations through Crowdin (#44)

### Fixed
* Fix bundle overfilling through item capability, Closes #45

<a name="1.21.1-2.11.2"></a>
## [1.21.1-2.11.2](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.1...1.21.1-2.11.2) - 2025-11-16 16:50:45 +0100


### Changed
* Optimize SlotlessItemHandlerWrapper#getLimit
  Previously, this would iterate over all slots, which could get expensive
  for inventories with a large number of slots.
  Related to CyclopsMC/ColossalChests#192

<a name="1.21.1-2.11.1"></a>
## [1.21.1-2.11.1](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.11.0...1.21.1-2.11.1) - 2025-11-15 05:45:03 +0100


### Fixed
* Fix wrong item serialization between size between 99 and 127
  Closes CyclopsMC/IntegratedTerminals#186

<a name="1.21.1-2.11.0"></a>
## [1.21.1-2.11.0](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.10.1...1.21.1-2.11.0) - 2025-11-11 15:36:34 +0100


### Added
* Add Recipe Handler to Visual Workbench
  Required for CyclopsMC/IntegratedCrafting#163

<a name="1.21.1-2.10.1"></a>
## [1.21.1-2.10.1](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.10.0...1.21.1-2.10.1) - 2025-10-17 15:16:06 +0200


### Changed
* Optimize equals and hashCode of recipes
  Related to CyclopsMC/IntegratedCrafting#156

<a name="1.21.1-2.10.0"></a>
## [1.21.1-2.10.0](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.12...1.21.1-2.10.0) - 2025-10-07 07:44:32 +0200


### Added
* Add SizedIngredient variant for getPrototypesFromIngredient (required for Integrated Mekanism)

### Fixed
* Clear recipe handler caches on server stop
* Fix not all shapeless recipes not being exposed correctly

<a name="1.21.1-2.9.12"></a>
## [1.21.1-2.9.12](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.11...1.21.1-2.9.12) - 2025-08-15 08:42:31 +0200


### Added
* Add translations through Crowdin (#42)
* Update PT_BR localization (#41)

### Fixed
* Remove energy from NBT equality filter config
  This fixes ID energy batteries incorrectly stacking in Integrated Terminals.
  Closes CyclopsMC/IntegratedDynamics#1542

<a name="1.21.1-2.9.11"></a>
## [1.21.1-2.9.11](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.10...1.21.1-2.9.11) - 2025-05-31 19:23:33 +0200


### Added
* Add getters in PrototypedIngredientAlternativesItemStackTag

<a name="1.21.1-2.9.10"></a>
## [1.21.1-2.9.10](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.9...1.21.1-2.9.10) - 2025-05-10 08:50:54 +0200


### Fixed
* Fix recipe simulation for stonecutter recipes

<a name="1.21.1-2.9.9"></a>
## [1.21.1-2.9.9](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.8...1.21.1-2.9.9) - 2025-05-07 17:18:00 +0200


### Fixed
* Fix extraction from non-zero tanks not working
  Closes CyclopsMC/IntegratedTunnels#335

<a name="1.21.1-2.9.8"></a>
## [1.21.1-2.9.8](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.7...1.21.1-2.9.8) - 2025-04-04 17:13:53 +0200


### Added
* Add nl_nl translations

### Fixed
* Fix wrong worker hasWork capability on brewing stand
* Fix recipes for <3x3 grids sometimes being invalid
* Fix bundle capability storing empty stacks
* Fix bundle item handler not supporting item removals
* Fix item entity capabilities not being added correctly

<a name="1.21.1-2.9.7"></a>
## [1.21.1-2.9.7](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.6...1.21.1-2.9.7) - 2024-12-10 15:45:16 +0100


### Changed
* Improve performance of DataComparator, required for CyclopsMC/IntegratedTerminals#139

### Fixed
* Fix Vanilla Furnace not accepting recipes with some empty inputs
  Closes CyclopsMC/IntegratedDynamics#1432

<a name="1.21.1-2.9.6"></a>
## [1.21.1-2.9.6](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.5...1.21.1-2.9.6) - 2024-11-10 14:09:31 +0100


### Fixed
* Fix Integrated Dynamics batteries not being auto-craftable
  Closes CyclopsMC/IntegratedCrafting#113

<a name="1.21.1-2.9.5"></a>
## [1.21.1-2.9.5](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.4...1.21.1-2.9.5) - 2024-10-13 17:28:43 +0200


### Fixed
* Fix mutation when serializing items with count > 99
  This caused desync issues in mods such as Integrated Terminals.
  Closes CyclopsMC/IntegratedTerminals#126

<a name="1.21.1-2.9.4"></a>
## [1.21.1-2.9.4](https://github.com/CyclopsMC/CommonCapabilities/compare/1.21.1-2.9.3...1.21.1-2.9.4) - 2024-08-21 17:47:56 +0200


### Fixed
* Fix incorrect RecipeDefinition#hashCode
  This fixes issues where some recipes could not be crafted.
  Closes CyclopsMC/IntegratedCrafting#110
* Refer to NeoForge's updateJSONURL instead of Forge's
* Correctly extract from slots with limit > 64
  This fixes issues with Integrated Tunnels and Crafting when interacting
  with mods such as Sophisticated Barrels.
  Closes CyclopsMC/IntegratedCrafting#106

<a name="1.21.1-2.9.3"></a>
## [1.21.1-2.9.3] - 2024-08-09 21:03:16 +0200


Added:
* Add missing serialization context when decoding ingredients
  This fixes a problem in Integrated Terminals where terminals break if
  they contain enchanted items.
  Closes CyclopsMC/IntegratedDynamics#1375

### Fixed
* Fix capability getter failing with void context capabilities
  This fixes crashes with the Integrated Dynamics world item importer,
  Closes CyclopsMC/IntegratedDynamics#1376
