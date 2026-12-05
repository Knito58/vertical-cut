# Changelog

## 1.1.0 (2026-12-05)

- New module: a slime ball in a module slot (Iron CRT and better) shows slime chunks in the Overworld.
  The cut gets a light green tint where it runs through a slime chunk below Y 40, and a round lamp in the
  top right corner lights green while you stand in one. A red cross on the lamp means it gets no answer:
  Nether or End, a server without the mod, or the server switched it off (`"slimeChunks": false`
  in `config/verticalcut.json`). The server works out the slime chunks, the client never gets the seed.

## 1.0.3 (2026-11-10)

- Netherite CRT: an angry neutral mob (like an Enderman) no longer flashes between red and green;
  it stays red for 3 seconds after it was last seen angry.

## 1.0.2 (2026-11-08)

- Finder bundle: any block as a sample now flashes exactly that block (TNT finds TNT).
- Netherite CRT: a TNT minecart shows as a hostile dot.

## 1.0.1 (2026-10-19)

- New key G (Open CRT modules) opens the module slots of the CRT that draws the cut, even when it sits
  somewhere in your inventory. The CRT's own slot is locked while the screen is open.
- Finder bundle with a chest: now finds everything that stores items or fluids, including modded drawers,
  tanks and pipes that only offer Fabric's transfer API.
- Stained glass panes were invisible in the cut; they now show in their glass color.
- Modded blocks without a map color, like the walls of Colossal Chests, were invisible in the cut.
  Blocks you can't walk through now show in the color of their texture.

## 1.0.0 (2026-10-17)

First release of the rewrite for Minecraft 26.3 (Fabric). Needed on client and server.

- Six CRTs (Coal-powered Rock Tomographs) from Stone to Netherite, each one made from the one before:
  Stone (caves, water, lava), Copper (ores, black and white), Iron (color, 64×64), Gold (zoom 32/64),
  Diamond (zoom 32/64/128, 3 module slots), Netherite (living things as dots, immune to interference,
  fire-proof).
- CRTs burn coal (4 minutes per coal by default, 60 to 600 seconds in the settings), refill themselves
  from your inventory and die like an old TV when they starve.
- Modules (sneak + right-click with the CRT): coal pouch (any bundle, burns anything a furnace burns),
  finder bundle (bundle with an amethyst shard; ores of the samples inside flash, modded ores via `c:` tags,
  a chest finds containers), lightning rod (shields against interference), compass (K locks the direction),
  spyglass (J looks one picture deeper), and the Depth Gauge (Y levels).
- Interference from lit portals and endermen.
- Advancement tab with a riddle for every tier.
- Settings via Mod Menu, including a color blind option.
