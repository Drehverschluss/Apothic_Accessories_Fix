# Credits

## Apothic Accessories Fix

Apothic Accessories Fix by Drehverschluss, licensed under the [MIT License](LICENSE). The license text is also in the root of the mod jar.

**How it's made:** I'm a solo dev. I come up with the ideas, design how everything works, and test and balance it myself. For the code I work with AI tools (Claude).

## Assets

The only asset is the mod logo, which is my own work. The mod ships no textures, sounds, data or other files of other mods.

## Mods it works with (not bundled)

The mod is compiled against Apotheosis, Apothic Attributes, Placebo and Curios (`compileOnly`, from public Maven repositories). No code of these mods is copied or bundled, and Apothic Accessories Fix is not made by or affiliated with their authors.

| Mod | Author | License (from the jar) | What the mod uses |
|---|---|---|---|
| [Apotheosis](https://www.curseforge.com/minecraft/mc-mods/apotheosis) | Shadows_of_Fire | MIT (code), All Rights Reserved (assets) | required; the public methods of gems and affixes that Apotheosis calls for armor, and the loot categories |
| [Apothic Attributes](https://www.curseforge.com/minecraft/mc-mods/apothic-attributes) | Shadows_of_Fire | MIT | required; its registry of equipment slots, and an optional mixin into `CuriosCompat` (equal bonuses) |
| [Placebo](https://www.curseforge.com/minecraft/mc-mods/placebo) | Shadows_of_Fire | MIT | nothing directly; Apotheosis needs it |
| [Apothic Compats](https://www.curseforge.com/minecraft/mc-mods/apothic-compats) | ianm1647 | MIT | nothing directly; it adds the accessory categories and slots for Apotheosis |
| [Curios API](https://www.curseforge.com/minecraft/mc-mods/curios) | C4 | LGPL-3.0-or-later | optional; its API to read the worn accessories |
| [Accessories](https://www.curseforge.com/minecraft/mc-mods/accessories) | Blodhgarm, chyzman, Dr.Zeal | MIT | optional; a mixin into `AccessoryAttributeBuilder` (simultaneous changes), which names the class only as text |
| [Accessories Compatibility Layer](https://www.curseforge.com/minecraft/mc-mods/accessories-compat-layer) | Blodhgarm | MIT | nothing directly; it makes the Accessories slots available through the Curios API |

## Project template

The project is based on the [MDK-1.21.1-ModDevGradle](https://github.com/NeoForgeMDKs/MDK-1.21.1-ModDevGradle) template by NeoForged.

## License

Apothic Accessories Fix is licensed under the [MIT License](LICENSE).
