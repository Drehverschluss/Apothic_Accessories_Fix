<p align="center">
  <img src="src/main/resources/apothic_accessories_fix.png" alt="Apothic Accessories Fix" width="160">
</p>

<h1 align="center">Apothic Accessories Fix</h1>

<p align="center">
  <img alt="Minecraft 1.21.1" src="https://img.shields.io/badge/Minecraft-1.21.1-5b8731">
  <img alt="NeoForge" src="https://img.shields.io/badge/NeoForge-21.1-e68c37">
  <img alt="License MIT" src="https://img.shields.io/badge/License-MIT-blue">
  <img alt="Server-side" src="https://img.shields.io/badge/Side-Server-8a6fc9">
</p>

💍 **Make the gems in your rings count.** Apothic Accessories Fix is a NeoForge mod for Minecraft 1.21.1 (Java 21) that
makes Apotheosis gems and affixes in accessory slots work like they do on armor.

> **Server-side.** All of the logic runs on the server. Players who join don't need the mod.

Apotheosis runs most gem and affix effects only for the items in your hands and armor slots. On a ring, a necklace or
any other accessory, only the attribute bonuses work; damage reduction, on-hit and when-hit effects and protection are
lost. With this mod they work there exactly like they do on armor, no more and no less.

It also fixes two bugs with the attribute bonuses: the same bonus on two rings only counted once, and with Accessories
bonuses could go missing or stay behind.

I built it mainly for my modpack [ImmersiveRPG & MineColonies](https://www.curseforge.com/minecraft/modpacks/immersiverpg-minecolonies),
but it works in any pack with Apotheosis and Apothic Compats.

- Wiki: [github.com/Drehverschluss/Apothic_Accessories_Fix/wiki](https://github.com/Drehverschluss/Apothic_Accessories_Fix/wiki)
- CurseForge: [curseforge.com/minecraft/mc-mods/apothic-accessories-fix](https://www.curseforge.com/minecraft/mc-mods/apothic-accessories-fix)
- Bug reports and suggestions: [issue tracker](https://github.com/Drehverschluss/Apothic_Accessories_Fix/issues)

## How it works

Apotheosis goes through the hand and armor slots when somebody takes damage or hits something. I do the same for the
accessories right next to it, with the same calls to the gems and affixes, so values and cooldowns stay exactly the same.

- **Which slots count:** the accessory slots that are registered with Apothic Attributes, e.g. by Apothic Compats. An item
  counts in a slot if its attribute bonuses would work there too. A ring in a ring slot counts, a ring in the general
  curio slot doesn't. Cosmetic slots never count.
- **Every item counts once**, and everything Apotheosis already handles itself (hands and armor) is left alone.
- **Cheap:** mobs without accessory slots are skipped right away.
- If the slots of some mod can't be read, they are turned off with one message in the log and the game keeps running.

The two fixes for attribute bonuses add no bonuses and change no values:

- **Equal bonuses:** Apotheosis gives a bonus the same id in both ring slots, and Minecraft only counts each id once. From
  the second slot of a type on, I add the slot to the id. Only bonuses from Apotheosis gems and affixes are touched.
- **Simultaneous changes:** when several slots change in the same tick, Accessories only keeps the bonuses of the first
  slot for each attribute. I make it keep all of them.

If a new version of Apothic Attributes or Accessories no longer fits one of these fixes, that fix turns itself off with a
message in the log and the game keeps running.

There is no client code and there are no network packets.

## Installation

1. Install NeoForge `21.1` (`21.1.265` or newer) for Minecraft `1.21.1`.
2. Install Apotheosis with its required mods, plus Apothic Compats and Curios for the accessory slots. Accessories is
   optional on top, with its Compatibility Layer.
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

- **Damage reduction** from gems and affixes works on accessories. A perfect Molten Breach gem in a ring takes 10 % off
  fire damage.
- **On-hit and when-hit effects** work on accessories, in melee and with projectiles. If your pack has a gem with such a
  bonus for rings, it can slow your target or give you a buff when you get hit.
- **Protection points** from gems and affixes work on accessories. Apotheosis itself has no gem or affix with them, but
  add-ons can.
- **Equal attribute bonuses** on two accessories of the same type count twice, like on two pieces of armor. Two rings with
  +6 % attack damage each really give both bonuses, and taking one off only removes its own.
- **With Accessories, no bonus goes missing or stays behind** when several accessories change at once, e.g. when you join,
  respawn or empty several slots in the same tick.

Apart from these two fixes, attribute bonuses on accessories already work without this mod. It adds no gems, affixes or
data of its own.

**Which gems have such effects on accessories?** Out of the box, Apothic Compats only gives accessories attribute bonuses,
with one exception: Molten Breach. Everything else comes from the datapacks of your modpack or from add-ons.

Good to know, because it works like this on armor too:

- The cooldown of an effect is stored on whoever gets the effect. With "on hit" gems every enemy has its own cooldown.
- The same gem in two rings shares its cooldown if it sits in the same socket position in both. In different positions
  each one has its own.
- Spells from Spell Engine don't trigger on-hit gems, neither on armor nor on accessories.

## Configuration

Common config `config/apothic_accessories_fix-common.toml`. The server's file counts, in singleplayer your own.

| Section | Option | Meaning |
|---|---|---|
| `effects` | `damageReduction` | Damage reduction on accessories (default `true`) |
| `effects` | `hitEffects` | Effects on accessories that trigger when the wearer hits something or gets hit (default `true`) |
| `effects` | `damageProtection` | Protection points on accessories (default `true`) |
| `attributes` | `stackEqualBonuses` | The same gem or affix bonus on two accessories of the same type counts twice (default `true`, needs a restart) |
| `attributes` | `fixSimultaneousChanges` | With Accessories: no bonus is missing or stays behind when several accessories change at once (default `true`, needs a restart) |

Attribute bonuses themselves always work, no matter what is set here.

## Data-driven customization

The mod has no data files. Change the gems and affixes themselves with a datapack for Apotheosis, e.g. values, cooldowns
and which accessory categories a gem works on. That is also how you give a gem an on-hit effect for rings.

## Mod compatibility

- **Apothic Compats** adds the accessory categories and slots for Apotheosis, so this is the mod you want next to mine.
  It needs Curios.
- **Curios** alone works.
- **Accessories** works through its Compatibility Layer together with Curios. The fix for simultaneous changes helps every
  accessory, not only the ones with gems or affixes. The bug is in
  Accessories itself (checked with `1.1.0-beta.54`, [reported here](https://github.com/wisp-forest/accessories/issues/430)).
- **Attribute screens** like the one of Apothic Attributes show the right values for players without the mod too. Only the
  item icon next to a bonus from the second slot on is missing for them.
- **Apothic Attributes** keeps handling the attribute bonuses on accessories. Other mods that register their own slots
  with it are supported too.

Known limits:

- Spells from Spell Engine don't trigger on-hit effects. This is the same for gems in armor.
- Only slots that are registered with Apothic Attributes count.
- If a mod adds one Apotheosis category for several slot types, the first slots of these types still share one id, so
  equal bonuses in them count once. Apothic Compats has no such category.
- Players without the mod don't see the item icon next to bonuses from the second slot on (see above).
- The two fixes for attribute bonuses turn themselves off if they don't fit the installed version of Apothic Attributes
  or Accessories.

## Project layout

| Package | Content |
|---|---|
| `com.drehverschluss.apothic_accessories_fix` | `ApothicAccessoriesFix` (entry point), `Config`, `AccessoryEffects` (the calls to gems and affixes), `AttributeFixes` (the two fixes for attribute bonuses), `OptionalMixinPlugin` (checks whether they fit) |
| `slots` | `AccessoryItems` finds the accessories that count |
| `compat.curios` | Reads the Curios slots; only loaded when Curios is installed |
| `mixin` | Hooks into the same two vanilla methods as Apotheosis (hit effects, protection points) |
| `mixin.optional` | The two fixes for attribute bonuses; the game also starts if they don't fit |

## Development

Requires Java 21. Apotheosis, Apothic Attributes and Placebo come from the Shadows of Fire Maven and Curios from the
Modrinth Maven (all compile only), so no local jars are needed to build.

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

1. `runClient` with the mods from the table above in `libs/test/`, survival mode.
2. Put a Molten Breach gem into a ring, wear it and compare `/damage @s 10 minecraft:on_fire` with and without the ring.
3. Put the ring into a cosmetic slot: it no longer helps.
4. Wear two rings with the same affix: both bonuses count. Take one off: only its own bonus is gone.
5. Switch the options in the config off one by one.

## License and credits

MIT, see [LICENSE](LICENSE) (also included in the jar). Details on all mods it works with are in [CREDITS.md](CREDITS.md).

- Made for [Apotheosis](https://github.com/Shadows-of-Fire/Apotheosis) by Shadows_of_Fire.
- Apothic Accessories Fix is an unofficial companion and not affiliated with any of these mods.
- Bug reports and suggestions: [issue tracker](https://github.com/Drehverschluss/Apothic_Accessories_Fix/issues).
