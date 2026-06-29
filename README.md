# Thalassa

Thalassa transforms Minecraft water into a more atmospheric environment without turning the ocean into an exploration-content mod.

The mod focuses on perception: underwater visibility, depth, fog, light, isolation, and optional deeper ocean worldgen.

## Current Status

Version: `0.4.0`

This is an early test build for Minecraft `1.21.1` on NeoForge. The core immersion features are usable, while the abyssal worldgen layer is still experimental and should be tested on new worlds or newly generated chunks.

## Requirements

- Minecraft `1.21.1`
- NeoForge `21.1.x`
- Topos Core `0.1.1`
- Physis API `0.0.2`
- Lithostitched, required for the optional deep-ocean and abyssal-ocean worldgen features.

## Features

- Client-side oceanic underwater depth tracking through Topos Core.
- Depth-based immersion zones:
  - Littoral / epipelagic: 1-15 blocks below the surface.
  - Mesopelagic / bathyal: 16-45 blocks below the surface.
  - Bathypelagic / midnight: 46-75 blocks below the surface.
  - Abyssopelagic: 76-110 blocks below the surface.
  - Hadal: 111+ blocks below the surface.
- Progressive vanilla underwater fog and visibility changes.
- Smooth fog transitions when entering, leaving, or descending through water.
- Optional Calm Bubbles behavior: bubble columns stay visible but no longer push or pull entities.
- Topos Core integration for spatial, liquid, water-body and oceanic depth context.
- Physis API integration for publishing ocean immersion state.
- Shader diagnostic overlay for checking depth, fog values, and active shader state.
- Optional true deep ocean worldgen for deeper vanilla deep-ocean biomes.
- Optional abyssal ocean biome variants with broader abyssal basin regions.
- Ocean monuments are blocked from abyssal ocean biomes while abyssal oceans remain tagged as deep oceans.

## Surface Waves

Surface waves are currently a work-in-progress research module, not a finished visual feature.

The current `0.3.x` work has validated the calculation side:

- surface sampling;
- water depth estimation;
- shore-distance estimation;
- directional procedural waves;
- rendering.

The current visual overlay is still a prototype and can appear as a visible layer near the water surface. It is useful for testing wave logic, but it is not the final ocean renderer. The next step is a shader-aware or mesh-based rendering approach that can reuse the validated sampling and wave calculations without exposing that test layer.

- `enable_surface_waves`
  - Legacy name for the first prototype.
  - Replaced internally by `enable_experimental_wave_overlay` so older local configs do not accidentally keep the visible overlay enabled.

- `enable_experimental_wave_overlay`
  - Enables or disables the experimental visual wave overlay.
  - Disabled by default.
  - Client-side only.
  - Does not modify collisions, hitboxes, water physics, or server state.

- `enable_surface_waves_v2`
  - Enables the current `0.3.x` visual wave prototype for testing.
  - Uses depth and shore distance so waves are calmer near shallow/coastal water and stronger offshore.
- Version `0.4.0` uses Topos Core for the main oceanic immersion context while the visual overlay remains experimental.

- `surface_wave_height`
  - Controls the vertical amplitude of the visual waves.
  - The current default is tuned higher for testing offshore/deep-water swell.

- `surface_wave_speed`
  - Controls wave animation speed.

- `surface_wave_scale`
  - Controls horizontal wave width.

- `surface_wave_radius`
  - Controls how far from the player wave surfaces are sampled.

- `surface_wave_grid_step`
  - Controls sampling/detail. Lower values are more detailed but heavier.

- `surface_wave_opacity`
  - Controls the visibility of the visual overlay.

## Experimental Worldgen

Worldgen features require Lithostitched at runtime.

- `enable_true_deep_oceans`
  - Makes vanilla deep-ocean biomes behave as true deep oceans.
  - Default depth multiplier: `2.25`.
  - This keeps deep oceans impressive without turning all of them into abyssal oceans.

- `enable_abyssal_oceans`
  - Adds dedicated abyssal ocean biome variants:
    - `thalassa:abyssal_ocean`
    - `thalassa:cold_abyssal_ocean`
    - `thalassa:frozen_abyssal_ocean`
    - `thalassa:lukewarm_abyssal_ocean`
  - Default depth multiplier: `3.25`.
  - Default regional rarity: `12%`.
  - Default regional scale: `768` blocks.
  - Large basin mode is enabled by default to favor broad abyssal ocean areas instead of compact pockets.
  - Regional smoothness is configurable to reduce spotty biome borders.

- `enable_hadal_trenches`
  - Still experimental.
  - Reserved for future large, rare, smoother hadal trench shapes.

## Ocean Monuments

Abyssal ocean biomes are added to the vanilla `#minecraft:is_deep_ocean` biome tag so other mods can still recognize them as true deep ocean biomes.

Ocean monument spawning is blocked separately by overriding `#minecraft:has_structure/ocean_monument` to list only the vanilla deep-ocean biomes. This keeps abyssal oceans deep-ocean compatible without making them monument spawn biomes.

## Shader Notes

The current fog system modifies the vanilla/NeoForge fog pipeline. Shader packs such as BSL through Iris can override or reinterpret that pipeline, so shader behavior may differ from vanilla.

Observed shader darkening at depth should be treated cautiously until tested with controlled comparisons: same location, same time, same depth, shader on/off, with screenshots or video.

The client config includes `enable_shader_diagnostic_overlay`, which displays the current Thalassa depth, computed fog values, and Physis/Iris shader state while underwater. This helps separate "Thalassa is applying its fog profile" from "the active shader pack visually uses or ignores that profile".

## Topos Core Notes

Thalassa `0.4.0` consumes Topos Core for the player's spatial and liquid context.

Topos Core distinguishes oceanic, river, aquifer and generic water. Thalassa applies its ocean immersion profile when Topos reports `liquidType = WATER` and `waterBodyType = OCEANIC`. Other water contexts are treated cautiously for now and are not forced through the full oceanic immersion path.

Physis API `0.0.2` remains the publication bridge for ocean immersion state and natural/perceptive conditions, while depth profiles and bands are owned conceptually by Topos Core.

## Design Boundaries

This mod does not add mobs, structures, loot, ores, equipment, bosses, hardcore oxygen systems, or a complete weather system.

Wakes, splashes, particles, sediments, vine physics, shader-specific wave injection, and ocean currents/streams are planned as later work.

## License

Apache-2.0. This is an original mod by andaragk.
