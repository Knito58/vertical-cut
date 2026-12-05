# Slime Ball

*New in version 1.1.0.*

A slime ball in a module slot of an **Iron CRT or better** (Stone and Copper don't take it).
It shows the slime chunks in the Overworld.

| Slime chunks in a cellar below Y 40, you stand in one | In the Nether: the lamp shows the red cross |
|---|---|
| ![Light green parts of the cut are slime chunks, the lamp top right is green](images/slime-chunks.png) | ![Nether lava sea in the cut, the lamp top right is crossed out in red](images/slime-nether.png) |

## What it does
- Where the cut runs through a slime chunk, everything **below Y 40** (where slimes spawn) gets a
  light green tint. Ores, flashing finder samples and cave edges still show through it.
- A diagonal cut follows the real chunk borders, column by column. It works at every zoom.
- A round **lamp** sits in the top right corner of the picture, with a bright ring around it:
  - **black**: you don't stand in a slime chunk,
  - **green**: you stand in a slime chunk,
  - **red cross**: it gets no answer (see below).
- Swamps are not shown; their slimes spawn anywhere at night, chunk or not.

## How it knows
Slime chunks come from the world seed, which only the server knows. The CRT asks the server about
the chunks along the cut, and the server answers which of them are slime chunks; the seed itself
never leaves the server. In single player your own game is the server, so it just works.

The lamp shows the red cross when
- you are in the Nether or the End (no slime chunks there),
- the server doesn't have Vertical Cut,
- the server switched it off: `"slimeChunks": false` in the server's `config/verticalcut.json`
  (on by default),
- no answer came within about 3 seconds.


---
[Home](Home.md) · [Getting Started](Getting-Started.md) · [Best Practice](Best-Practice.md)
