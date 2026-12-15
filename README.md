# Realistic Trees (Phase 1) — Minecraft 26.2 Fabric Client Mod

Client-side only visual mod for **Minecraft Java Edition 26.2** (Fabric) transforming naturally generated trees into organic 3D botanical structures:

- **16-sided tapered organic trunks** with root buttress flares and continuous UV-mapped vanilla bark textures.
- **Recursive 3D fractal branching** (primary limbs at 30°–60°, secondary branches, tertiary branches, and hundreds of delicate outer twigs).
- **Organic 3D foliage clusters** anchored onto outer twig tips inside natural leaves, honoring vanilla biome foliage color tinting.
- **100% Gameplay Safe**: Inventory items, hotbar icons, dropped items, held items, stripped logs, and player-placed logs/leaves (`persistent=true` or placed by player) remain 100% vanilla cubes.
- **Modpack & Mobile Safe**: Built strictly on standard Fabric Rendering API (`FabricBlockStateModel` + `QuadEmitter`) for full compatibility with Sodium 26.2, Iris Shaders, ImmediatelyFast, MoreCulling, Entity Culling, and OpenGL ES / LTW (MojoLauncher).

## Build Instructions

Push this repository to GitHub; the included `.github/workflows/build.yml` workflow will automatically build the `.jar` using Gradle 9.5.1 and upload it under GitHub Actions Artifacts.
