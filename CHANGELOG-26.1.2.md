# Changelog for Minecraft 26.1.2
All notable changes to this project will be documented in this file.

<a name="26.1.2-2.12.3"></a>
## [26.1.2-2.12.3](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.12.2...26.1.2-2.12.3) - 2026-12-26 07:48:19


### Changed
* Saturate storage wrapper sums instead of throwing on overflow

### Fixed
* Fix simulated crafting output of recipes that match a special recipe (#63)

<a name="26.1.2-2.12.2"></a>
## [26.1.2-2.12.2](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.12.1...26.1.2-2.12.2) - 2026-12-24 11:10:26 +0100


### Fixed
* Fix ingredient lists only keeping their first item (#60)
  Ingredient lists in recipe files, such as the wool of dyed wool recipes and
  the coal or charcoal of torches, were converted into only their first
  item, which caused issues with Integrated Crafting.

<a name="26.1.2-2.12.1"></a>
## [26.1.2-2.12.1](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.12.0...26.1.2-2.12.1) - 2026-12-22 08:16:30 +0100


### Changed
* Use NeoForge's shulker box and bundle item handlers (#59)

<a name="26.1.2-2.12.0"></a>
## [26.1.2-2.12.0](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.11.8...26.1.2-2.12.0) - 2026-12-21 12:25:45 +0100


### Added
* Add push-based storage change notifications for Integrated Storage (#54)

### Fixed
* Fix storageExtractItem always using slow fallback (#49)

<a name="26.1.2-2.11.8"></a>
## [26.1.2-2.11.8](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.11.7...26.1.2-2.11.8) - 2026-06-14 14:54:10 +0200


### Added
* Add translations through Crowdin (#48)

### Changed
* Optimize IngredientMatcherFluidStack#isEmpty method

<a name="26.1.2-2.11.7"></a>
## [26.1.2-2.11.7](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.11.6...26.1.2-2.11.7) - 2026-05-16 14:45:25 +0200


### Changed
* Avoid inefficient DataComparator usage when not necessary

<a name="26.1.2-2.11.6"></a>
## [26.1.2-2.11.6](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.11.5...26.1.2-2.11.6) - 2026-04-28 19:53:11 +0200


### Added
* Restore visual workbench compat

<a name="26.1.2-2.11.5"></a>
## [26.1.2-2.11.5](https://github.com/CyclopsMC/CommonCapabilities/compare/26.1.2-2.11.4...26.1.2-2.11.5) - 2026-04-24 19:23:42 +0200


### Fixed
* Fix RecipeDefinitions failing to deserialize on clients

<a name="26.1.2-2.11.4"></a>
## [26.1.2-2.11.4] - 2026-04-22 19:52:02 +0200


Initial 26.1.2 release
