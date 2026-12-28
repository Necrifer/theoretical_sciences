# libs/

Put these jars here before running `gradlew build`. They are compiled against only (never bundled), because
the mod's EMI, AE2 and Jade integrations use their APIs (none of them is needed to play):

| Mod | Version used | Get it from |
|---|---|---|
| EMI | `emi-1.1.24+1.21.1+neoforge.jar` | CurseForge / Modrinth |
| Applied Energistics 2 | `appliedenergistics2-19.2.18.jar` | CurseForge / Modrinth |
| Jade | `Jade-1.21.1-NeoForge-15.10.6.jar` | CurseForge / Modrinth |

Newer versions of the same Minecraft version should work too. JEI, KubeJS and Rhino come from Maven
automatically (see `build.gradle`).

`magic-api-stubs.jar` (Botania, Astral Sorcery, Nature's Aura and Thaumaturge) is made by this project itself: it
holds just the parts of those four mods' APIs that `compat/magic` calls, so the mod builds without the real mods.
Its source is in `tools/magic-api-stubs/`; to rebuild it, see the README there. It is never bundled either: in game
the real mods supply those classes, and without them the mod never touches them.
