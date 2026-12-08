<!-- Logo will be added later:
<p align="center">
  <img src="src/main/resources/apothic_accessories_fix.png" alt="Apothic Accessories Fix" width="160">
</p>
-->

<h1 align="center">Apothic Accessories Fix</h1>

<p align="center">
  <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft-1.21.1-5b8731">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1-e68c37">
  <img alt="License MIT" src="https://img.shields.io/badge/License-MIT-blue">
  <img alt="Server-side" src="https://img.shields.io/badge/Side-Server-8a6fc9">
</p>

💍 **Make the gems in your rings count.** Apothic Accessories Fix is a NeoForge mod for Minecraft 1.21.1 (Java 21) that
makes Apotheosis gems and affixes in accessory slots work like they do on armor.

> **Work in progress.** I'm still building this mod. Right now it is only the project base and changes nothing in the
> game yet.

Apotheosis runs most gem and affix effects only for the items in your hands and armor slots. On a ring, a necklace or
any other accessory, only the attribute bonuses work; damage reduction, on-hit and when-hit effects and protection are
lost. I want these effects to work there exactly like they do on armor, no more and no less.

## Screenshots

<!-- Screenshots will be added later. -->

## How it works

All of the logic runs on the server. There is no client code and there are no network packets.

<!-- Details will be added later. -->

## Installation

1. Install NeoForge `21.1` (`21.1.265` or newer) for Minecraft `1.21.1`.
2. Install Apotheosis with its required mods, plus Curios or Accessories and Apothic Compats for the accessory slots.
3. Put the mod's jar into the `mods` folder of the **server**. Players who join don't need it. For singleplayer, put it
   into the `mods` folder of your game.

| Mod | Version in my test setup | Needed |
|---|---|---|
| Apotheosis | `1.21.1-8.9.0` | required |
| Apothic Attributes | `1.21.1-2.11.0` | required (also by Apotheosis) |
| Placebo | `1.21.1-9.9.4` | required by Apotheosis |
| Apothic Compats | `0.2.6.1` | optional (gem and affix categories for accessories) |
| Curios | `9.5.1+1.21.1` | optional (accessory slots) |
| Accessories | `1.1.0-beta.54+1.21.1` | optional (accessory slots, together with the Accessories Compatibility Layer `0.1.13` and Curios) |

## What it does

- **Damage reduction** from gems and affixes on accessories (*planned*)
- **On-hit and when-hit effects** from gems and affixes on accessories (*planned*)
- **Protection** from gems and affixes on accessories (*planned*)

Attribute bonuses on accessories already work without this mod, so it leaves them alone. It adds no gems, affixes or
data of its own.

## Configuration

<!-- Will be added later. Planned: one switch per kind of effect. -->

## Data-driven customization

<!-- Will be added later. -->

## Mod compatibility

<!-- Will be added later. -->

## Project layout

| Package | Content |
|---|---|
| `com.drehverschluss.apothic_accessories_fix` | `ApothicAccessoriesFix` (entry point) |

## Development

Requires Java 21. No local jars are needed to build.

For the dev runs, every jar in `libs/test/` (git-ignored) is added via `localRuntime`. Apotheosis, Apothic Attributes
and Placebo have to be in there, otherwise the game stops with a missing dependency.

```
./gradlew build        # jar in build/libs
./gradlew runClient    # dev client (game directory run/)
./gradlew runServer    # dev dedicated server (game directory run-server/, accept the EULA on first start)
```

With a `local.properties` (see [local.properties.example](local.properties.example)), `runPackClient` and
`runPackServer` start a whole modpack with the mod from the sources.

### Testing

<!-- Will be added later. -->

## License and credits

MIT, see [LICENSE](LICENSE) (also included in the jar).

- Made for [Apotheosis](https://github.com/Shadows-of-Fire/Apotheosis) by Shadows_of_Fire.
- Apothic Accessories Fix is an unofficial companion and not affiliated with any of these mods.
- Bug reports and suggestions: [issue tracker](https://github.com/Drehverschluss/Apothic_Accessories_Fix/issues).
