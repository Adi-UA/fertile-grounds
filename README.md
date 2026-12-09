<p align="center">
  <img src="docs/icon.png" width="96" alt="Fertile Grounds icon">
</p>

# Fertile Grounds

[![build](https://github.com/Adi-UA/fertile-grounds/actions/workflows/build.yml/badge.svg)](https://github.com/Adi-UA/fertile-grounds/actions/workflows/build.yml)

[![Modrinth downloads](https://img.shields.io/modrinth/dt/fertile-grounds?logo=modrinth&label=Modrinth)](https://modrinth.com/mod/fertile-grounds) [![CurseForge downloads](https://img.shields.io/curseforge/dt/1627313?logo=curseforge&label=CurseForge)](https://www.curseforge.com/minecraft/mc-mods/fertile-grounds)

I originally started this little farming mod for my partner and me to play on our private server. It began as a few richer soils that save you from bone-mealing the same field over and over, and it grew from there: a shy Bean Fairy who visits at night, hotels for fairies who decide to stay, and, late in the game, whole gardens the fairies build for you.

**Richer soil, shy edamame fairies, and a farm that grows a little faster every day.** Fertile Grounds is a cozy mod for Fabric, NeoForge, and Forge that keeps the vanilla look and plays nicely with big farming mods. Get it on [Modrinth](https://modrinth.com/mod/fertile-grounds) or [CurseForge](https://www.curseforge.com/minecraft/mc-mods/fertile-grounds).

![Bean Fairies hovering over a flower-filled Fairy Grove at night, lit by lanterns](docs/media/hero.jpg)

## Your guide book

Every player gets a **Fertile Grounds Guide** the first time they join a world with the mod. It explains every feature in a few short pages, in your own language. Lost it? Craft a new one from a **Book** and **Bone Meal**. You can also [read the guide here on GitHub](docs/GUIDE.md), along with every setting you can change.

## Grow more, work less

<table align="center">
  <tr>
    <td align="center"><img src="docs/media/textures/enriched_dirt.png" width="96" alt="Enriched Dirt"><br><b>Enriched Dirt</b><br>Dirt + Bone Meal</td>
    <td align="center"><img src="docs/media/textures/enriched_farmland_top.png" width="96" alt="Enriched Farmland"><br><b>Enriched Farmland</b><br>till it with a hoe</td>
    <td align="center"><img src="docs/media/textures/enriched_sand.png" width="96" alt="Enriched Sand"><br><b>Enriched Sand</b><br>Sand + Bone Meal</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/media/textures/super_enriched_dirt.png" width="96" alt="Super Enriched Dirt"><br><b>Super Enriched Dirt</b><br>add Glowstone Dust</td>
    <td align="center"><img src="docs/media/textures/super_enriched_farmland_top.png" width="96" alt="Super Enriched Farmland"><br><b>Super Enriched Farmland</b><br>the fastest soil</td>
    <td align="center"><img src="docs/media/textures/fertilizer.png" width="96" alt="Fertilizer"><br><b>Fertilizer</b><br>upgrades soil in place</td>
  </tr>
</table>

- **Enriched Soil** gives your crops a free pinch of bone meal now and then, so they grow about 4 times faster, or 11 times faster on **Super Enriched** soil.
- **Fertilizer** upgrades the farm you already have, right under your crops. No digging up, no replanting.

## Meet the Bean Fairy

![A Bean Fairy floating down to a farm at night and growing the crops in rings](docs/media/fairy_visit.gif)

- Some nights, a tiny Bean Fairy floats down and grows a whole patch of crops at once. **Fairy Dust** calls one on purpose.
- Flowers and beehives make your farm more welcoming, and under a full **Harvest Moon** fairies visit three times as often.
- Fairies sometimes leave a gift behind. Bigger farms get better gifts.

## Catch a fairy

![Sneaking up on a lingering Bean Fairy and catching it in a glass bottle](docs/media/fairy_in_bottle.gif)

After its work, a fairy stays for a minute. Sneak up slowly, since running scares it off, and use a **Glass Bottle** on it. A jarred fairy slips away after 3 days, so give it a home before then.

## Give it a home

![Brushing a Fairy Hotel hanging from a pergola, with hearts and sparkles](docs/media/hotel_petting.gif)

- Build a **Fairy Hotel** and your fairy moves in for good. Hotels stand or hang like lanterns.
- A hotel fairy helps nearby crops grow, fills beehives with honey, keeps creepers away, and stops trampling. You even walk a little faster near it.
- Brush the hotel once a day. Fairies love it, and they help a little more after.

## Hear when it's harvest time

![A Chime Hotel ringing over a ripe wheat field while a redstone lamp blinks](docs/media/chime_hotel.gif)

Upgrade a hotel to a **Chime Hotel** with a Note Block and a Spyglass. Its fairy watches the field and rings a soft chime when the crops are ready. Put a comparator behind it, and the chime sends a redstone signal to a lamp or a farm machine.

## Grow a Fairy Grove

![Fairies circling a shrine while a lantern-lit garden of farm plots grows out from it](docs/media/fairy_grove.gif)

A cozy farm is fun. Breaking 400 dirt blocks to build one the first time is not. So late in the game, build a shrine: a Chime Hotel on Super Enriched Dirt, with hotel fairies around it and flowers nearby. Give it a **Diamond**, and its fairies turn the land around it into a leveled, lantern-lit garden of watered farm plots, hedges, and beehives. If anything built by a player is in the way, the shrine tells you and keeps your diamond.

## Little extras

- Optional **[Jade](https://modrinth.com/mod/jade)** tooltips show soil boosts, coming visits, and how many crops are ready, on Fabric and NeoForge (on 1.20.1, Fabric and Forge show whether a hotel's fairy was petted).
- Wandering Traders sometimes sell Fairy Dust and Fertilizer.
- Its own advancement tab, with seven advancements to earn.

## Built to fit in

Compatible with Sodium, Iris, Farmer's Delight, AppleSkin, etc., and plays nicely in modpacks. Feel free to include it in yours. Here's how it stays out of the way:

- **It builds on vanilla.** The new farmland is vanilla farmland underneath, so crops, hoes, and other mods' farming tools treat it like the real thing. No world generation changes, and no new biomes or ores.
- **Tags instead of hard-coded lists.** Fairies grow anything in the crops tag and count flowers from the shared `c:flowers/small` tag, so crops and flowers from other mods join in with no extra code.
- **Light touch on Minecraft's code.** It uses each loader's own hooks wherever it can, with only four small mixins, each for a spot no loader covers. Fewer mixins means fewer clashes with other mods.
- **Optional extras stay optional.** Jade support loads only when Jade is installed, and the tests run with and without it.
- **Settings live in the world.** Every number is a gamerule, so a server sets them once and every player sees the same rules, and datapacks can replace the trades, gift loot, and tags.
- **Tested in the game.** About 100 automated in-world tests run on every build for each Minecraft version and each loader, along with a check that the game loads every model and texture with no warnings.

## Versions

Fertile Grounds 2.0 runs on Minecraft **26.1, 26.2, 26.3, 1.21.11, 1.21.10, 1.21.1, and 1.20.1** on **Fabric** with [Fabric API](https://modrinth.com/mod/fabric-api), **NeoForge**, and **Forge**, whose jars need nothing else (on 26.1, they need Minecraft 26.1.2). On 1.20.1 there are Fabric and Forge jars, and a NeoForge jar is TBD. Jade tooltips work on Fabric and NeoForge, and on 1.20.1 on Fabric and Forge, since Jade has no Forge build for the newer versions. Older Minecraft scrambles its code and lacks some newer blocks, so 1.20.1 and 1.21.x stay on 2.0; new features after that come to 26.1 and newer. On 1.21.1 and 1.20.1 a few details differ: for example, the Empty Fairy Hotel takes Glow Berries instead of a Firefly Bush.

Running a server? [RealisticNode](https://realisticnode.com/fertilegrounds) gives 30% off your first month with code `FERTILEGROUNDS` (partner code, no commission).

## For modpack makers

Every number is a gamerule, and crops and flowers come from tags, so modded content works without code. The [guide](docs/GUIDE.md#settings-and-commands) lists every setting with a ready-to-paste command, and [docs/DETAILS.md](docs/DETAILS.md) has the exact numbers, recipes, and tags.

## Contributing

Bug reports, ideas, translations, and code are all welcome. [CONTRIBUTING.md](CONTRIBUTING.md) explains how to set up the project, how features are planned, and how the tests work. Found a security problem? See [SECURITY.md](SECURITY.md).

## AI use

I build Fertile Grounds using Claude Code to write most of the code, tests, and documentation. But I plan features, review the work, and approve each step using standardized workflows with [OpenSpec](https://github.com/Fission-AI/OpenSpec) and evals via unit and GameTest. Each build runs about 100 automated tests, and I test how the game looks, sounds, and feels myself.

I hand-draw or trace every texture in Aseprite using vanilla textures, so no AI-made textures are included. Claude only creates guides to help me understand how UV unwrapping works.

All the code is also always open source on [GitHub](https://github.com/Adi-UA/fertile-grounds) for transparency.

## Feedback and license

Found a bug or have an idea? [Open an issue](https://github.com/Adi-UA/fertile-grounds/issues/new/choose), or share your farm in [Discussions](https://github.com/Adi-UA/fertile-grounds/discussions). MIT licensed, see [LICENSE](LICENSE).

## Server hosting

[![RealisticNode server hosting](docs/media/realisticnode_banner.png)](https://realisticnode.com/fertilegrounds)

Code `FERTILEGROUNDS` gives 30% off your first month. Partner code, no commission.
