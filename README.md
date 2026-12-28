# The End Update (Fabric, Minecraft 26.3) - v0.1, not yet compiled or play-tested

## Build
1. Install JDK 25.
2. Get the example mod template for 26.3 from https://fabricmc.net/develop (it includes the Gradle wrapper).
3. Delete the template's `src`, then copy this project's files over it (overwrite).
4. In gradle/wrapper/gradle-wrapper.properties use Gradle 9.6.0 or newer.
5. Run `./gradlew build` (Windows: `gradlew build`). The mod is build/libs/endupdate-0.1.0.jar.
6. Put it in `mods` with Fabric Loader and Fabric API.

## Play (use a NEW world, or unexplored outer End chunks)
- Kill the dragon: beams, sound, and a rift 40 blocks above the fountain.
- Sneak under the rift to float up. A return rift is behind you on arrival.
- Dragon already dead? It triggers when you next visit the fountain, or run `/endupdate activate`.
- `/endupdate beams_off` removes the beams (stand near the towers).

| Biome | Structure | Boss | Drops |
|---|---|---|---|
| Void Grove | Sentinel citadel | Void Sentinel | Void Fang |
| Shardlands | Crystal ring | Shard Behemoth | Gravity Core |
| Rift Wastes | Archon spire | Rift Archon | Rift Staff, Void Feather |

Right-click a structure's altar to summon its boss. Find one with `/locate structure endupdate:sentinel`
(or `behemoth`, `archon`).
