![The start screen of Strafer](docs/start.png)

----------

# The Port

This is Strafer, the first one: the small game that Razvan Tudosie and [Mihai Stoica](https://github.com/KOTerra) made in [Greenfoot](https://www.greenfoot.org/door), and the start of what later became [Strafer Liberator](https://github.com/KOTerra/StraferLiberator).

Greenfoot games only run where Java and Greenfoot do. So, like its bigger brother, Strafer was moved to [libGDX](https://libgdx.com/), and it now runs on Windows, Linux and macOS, and in the browser on computers and phones.

Unlike its bigger brother, nothing was added. **This is a direct port of the classic game**: the same levels, pictures and sounds, the same speed, even the same bugs. Only the text is new: the original is in Romanian, and this version is in English. The game's own code is almost untouched. What changed is what stands under it: a small replacement for the Greenfoot library, written for this port.

**[Play it in the browser](https://mars-zero.dedyn.io/strafer1/)**, or [in Romanian](https://mars-zero.dedyn.io/strafer1/?lang=ro), as it was.

# The Competition

The original Strafer won **second place** at [Programează în Greenfoot 2021](https://adfaber.org/en/castigatorii-competitiei-java-programeaza-in-greenfoot-2021/), the fifth edition of the Java competition organized by Adfaber in Romania, out of 56 validated projects.

# The Story

![The ship after the crash](docs/planet.png)

It is the year 2420. The InterPlanetary Confederation for the Conquest and Colonization of Space is at war with the people of faraway planets. The ship SG-169 carries plasma weapons to the planet Qui-Riez, and flies straight into an asteroid storm.

The ship does not make it. The astronaut does, on a planet nobody knows, next to a burning wreck. The way home leads past droids, goblins, a cave, and whoever is in charge here.

# The Game World

![In the asteroid storm](docs/space.png)

The story goes through four parts:
- **Space**: destroy 50 asteroids with three lives
- **The ship**: find a way out, and something to defend yourself with
- **The planet**: droids, goblins, and a chase
- **The cave and the castle**: a sword, more goblins, and the leader of the planet

There is also **Endless Space**: the asteroids again, but they never stop.

![Outside the ship](docs/outside.png)

# Gameplay

![Running from goblins](docs/run.png)

| | Keyboard | Phone |
|---|---|---|
| Move | W A S D | left pad |
| Look around | arrows | right pad |
| Laser | arrow + space | right pad |
| Sword | arrow + Q | right pad, after a tap on the small button |
| Pause | P | the two bars |

In the ship, the arrows also steer, and space alone fires.

![A fight in the castle](docs/fight.png)

- The laser and the sword only work while you look somewhere with the arrows. You can walk one way and shoot another.
- The sword does more damage than the laser, and stops the droids' shots.
- The goblins find their way around walls, so running in a straight line is not a plan.
- The strange fruit heals you.

![On a phone](docs/phone.png)

# Graphics / Sound

Everything comes from the original project, except the English text, which is written in a similar font. The animated GIFs were unpacked into frames and the long WAV files became MP3s, so the whole game is a download of about 4 MB in the browser.

# Saves

The game saves when a new part starts, and the menu then shows a button to continue. On a computer the save is in `.prefs/strafer-1` in your user folder; in the browser it stays in that browser.

# Version Details

| | Windows / Linux / macOS | Browser |
|---|---|---|
| Resolution | 1200 x 600, scaled to the window | 1200 x 600, scaled to the page |
| Game speed | 70 steps per second, as in Greenfoot | the same |
| Input | mouse and keyboard | mouse and keyboard, or touch |
| Sound | yes | after the first click, as browsers ask |

# Building It

You need a JDK, version 17 or newer. On Windows write `gradlew` instead of `./gradlew`.

```
./gradlew :desktop:run      # play it
./gradlew :desktop:dist     # desktop/build/libs/strafer.jar, runs with a double click where Java is installed
./gradlew :web:site         # web/build/site, a folder for any web server
```

For the Romanian text on a computer: `java -jar strafer.jar ro`.

The browser version needs a web server; opening `index.html` from the disk does not work. To try it: `python -m http.server -d web/build/site`, then http://localhost:8000.

# How It Works

| Folder | What is in it |
|---|---|
| `core/src/strafer` | the original classes. New here: `StraferGame` (runs the game), `TouchPads`, `Ceas` (the clock), and `File` and `GifImage`, which replace the originals |
| `core/src/greenfoot` | the replacement for Greenfoot: `World`, `Actor`, `GreenfootImage`, `GreenfootSound` and the rest |
| `desktop`, `web` | the launchers. The browser version is made with [gdx-teavm](https://github.com/xpenatan/gdx-teavm) |
| `assets` | pictures and sounds, made from `STRAFER.gfar` by `tools/convert_assets.py` |
| `tools/english.py`, `core/src/strafer/English.java` | the translation: text in pictures, and text in the code |
| `STRAFER.gfar` | the original project, opens in Greenfoot |

The `greenfoot` package only has what Strafer uses, but it follows Greenfoot's rules: whole-number positions, turned collision boxes, actors that act and are drawn in the order they were added. It is a good start for porting another Greenfoot game.

# Credits

The original game, made in Greenfoot:
- [Razvan Tudosie](https://github.com/Mars-Zero)
- [Mihai Stoica](https://github.com/KOTerra), contributor to the original game

The libGDX port is in this repository, by Razvan Tudosie.

`GifImage` follows the class of the same name by Michael Berry and Neil Brown, from the Greenfoot library. The text on the screen uses Liberation Sans (SIL Open Font License), and the English pictures use monogram by Vinícius Menézio (CC0).
