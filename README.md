![ClickGUI](clickgui.jpg)

# FutureX

FutureX is a Minecraft **1.12.2** Forge client with **102 modules**, a drag-and-drop ClickGUI, a built-in console, a HUD editor and **Baritone** bundled in.

## Requirements

- Minecraft 1.12.2
- Forge `1.12.2-14.23.5.2864`
- Java 8

## Installation

1. Install Forge 1.12.2 (`1.12.2-14.23.5.2864`) or newer for 1.12.2.
2. Put `FutureX-1.0.0.jar` into your `mods` folder.
3. Launch the game — the window title changes to `FutureX v1.0.0`.

## Opening the ClickGUI

Press **`,`** (comma) by default. The ClickGUI is organized into category frames
(Client, Combat, Player, Miscellaneous, Movement, Render, Bot).

- **Left-click** a module to enable/disable it.
- **Right-click** a module to expand its settings.
- Drag frames by their header to move them.

### Changing keybinds (including the ClickGUI key)

Every module — ClickGUI and Console included — has its own bind:

1. Open the ClickGUI with **`,`**.
2. Right-click the module to expand its settings.
3. Click the **`Bind: ...`** row so it shows `Listening ...`.
4. Press the key you want to assign.
   - `Esc` cancels binding.
   - `Backspace` clears the bind (sets it to none).

The same works for in-module `Keybind` settings. Binds are saved in the config (see below).

## Console and client commands

There is **no chat command prefix** in FutureX — client commands are **not** typed into
the in-game chat. They are typed in the built-in **Console** window:

1. Press **`;`** (semicolon) by default (or click the Console icon on the bottom bar).
2. Click the input field at the bottom of the Console window.
3. Type the command **without any prefix** and press `Enter` (or click `Enter`).

You can rebind the Console key the same way as any other module bind (see above).
Type `commands` in the Console to list all commands in-game.

| Command | Usage | Description |
|---|---|---|
| `toggle` | `toggle [module name]` | Toggles a module |
| `drawn` | `drawn [module name]` | Shows/hides a module in the array list |
| `modules` | `modules` | Lists all modules |
| `commands` | `commands` | Lists all available commands |
| `client` | `client [new client name]` | Changes the client name |
| `config` | `config` | Opens the config folder |
| `panic` | `panic` | Toggles off everything enabled |
| `friend` | `friend [add/remove] [player name]` | Adds/removes a friend |
| `enemy` | `enemy [add/remove] [player name]` | Adds/removes an enemy |
| `peek` | `peek` | Preview the contents of a shulker box in your hand |
| `spawn` | `spawn [name]` | Spawns a fake player |
| `dupe` | `dupe [x] [y] [z]` | Sets the starting position for the dupe |
| `hclip` | `hclip [distance]` | Teleports you in the horizontal direction |
| `vclip` | `vclip [height]` | Teleports you in the vertical direction |
| `goto` | `goto [x] [y] [z]` | Baritone: path to the given coordinates |
| `cancel` | `cancel` | Baritone: cancel the current pathing goal |

## Baritone

Baritone is bundled with the client, so you do **not** need to install it separately.
The **Baritone** module (ClickGUI → Client) is always enabled and only contains settings,
such as: place/break blocks, parkour, sprint, water bucket fall, allow downward movement,
vines, lava, water, avoidance of dangers, jump at build height, and rendering the path/goal
with custom colors.

Using Baritone from the Console:

1. Open the Console with **`;`** and click the input field.
2. Path to coordinates:

   ```
   goto 100 64 -200
   ```

   Always provide all three numbers (`x y z`). Baritone paths to the X/Z goal.

3. Stop pathing:

   ```
   cancel
   ```

Baritone's own in-chat commands (default prefix `#`) also work in the regular game chat,
for example `#goto 100 64 -200` or `#cancel`.

## Config

Settings, keybinds, GUI layout, friends and enemies are saved automatically on game
shutdown to a `futurex/` folder inside your game directory:

- `futurex/modules/` — module settings and binds
- `futurex/gui/` — ClickGUI/HUD layout
- `futurex/social/` — friends and enemies

Use the `config` console command to open that folder.

## Module categories

- **Client** — Baritone settings, Capes, ClickGUI, Colors, Console, ClientFont, HUD, Social
- **Combat** — Aura, AutoCrystal, AutoTotem, Surround, TriggerBot-style helpers, etc.
- **Player** — AutoMine, Blink, FastPlace, Reach, Swing, etc.
- **Miscellaneous** — AntiAFK, AutoFish, ChatLogger, FakePlayer, Notifier, Timer, etc.
- **Movement** — Flight, Sprint, Speed, Step, Scaffold, ElytraFlight, etc.
- **Render** — ESP, StorageESP, Tracers, NameTags, FullBright, Trajectories, etc.
- **Bot** — Milo

## Building from source

Requirements: JDK 8.

```bash
./gradlew jar
```

The built mod JAR is produced at `build/libs/FutureX-1.0.0.jar`.

> **Do not delete the `libs/` folder.** `libs/futurex-runtime.jar` is required to build:
> it is on the compile classpath and its contents (bundled Baritone classes and its mixin
> config) are packed into the final JAR. Keep `gradle/mappings/` intact as well — it is
> used by the build as the mapping snapshot.
