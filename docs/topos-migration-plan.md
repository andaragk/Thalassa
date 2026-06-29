# Thalassa 0.4.x Topos Migration Plan

This note prepares the gradual migration from Thalassa's internal spatial/depth logic and Physis-only ocean vocabulary toward Topos Core.

The goal is not to rewrite Thalassa 0.3.5 behavior immediately. Thalassa should keep its current alpha behavior stable while Topos grows into a shared spatial layer for GK Studio projects.

## Architectural Split

Topos answers "where?"

It should provide shared spatial context:

- dimension and position context;
- absolute Y, eye/block Y, surface Y, sea level, and water surface Y;
- vertical environment;
- water depth and distance to floor/seafloor when known;
- generic depth profiles and depth bands;
- shore distance helpers later;
- deterministic regional mask helpers later.

Physis answers "under which physical or natural conditions?"

It should keep natural-world condition vocabulary:

- low visibility;
- filtered light;
- pressure or pressurized environments;
- shader awareness if it remains useful across natural systems;
- compatibility vocabulary such as `OceanDepthBand`, `OceanCondition`, `PhysisOcean`, and `OceanImmersionState` for the current alpha line.

Thalassa answers "what does the ocean do?"

It should keep ocean-specific behavior:

- underwater fog;
- darkness and isolation values;
- ocean immersion state publishing;
- surface waves and rendering experiments;
- true deep-ocean and abyssal-ocean worldgen;
- abyssal biome variants;
- Thalassa configs;
- Thalassa-specific visual diagnostics.

## Current Candidates For Later Migration

These Thalassa concepts are spatial and should eventually move behind Topos queries:

- `WaterDepthAnalyzer`: surface lookup, eye Y, and depth-below-water-surface calculation.
- `WaterDepthState`: compact water-depth result.
- `DepthZone`: oceanic depth band mapping.
- `OceanSurfaceSampler`: water surface sampling, water depth, shore distance, and regional wave direction inputs.
- `AbyssalOceanRegion`: deterministic 2D regional mask logic.

## Compatibility Strategy

For Thalassa 0.4.x, avoid a hard behavior change.

Recommended order:

1. Keep the current Thalassa depth analyzer as the source of behavior.
2. Add an optional adapter that can convert Thalassa's current depth state into a Topos `ToposContext`.
3. Map Thalassa `DepthZone` values to Topos' oceanic `DepthProfile` / `DepthBand`.
4. Keep publishing `OceanImmersionState` through Physis for compatibility.
5. Only after Topos Core is stable, let Thalassa read spatial data from Topos directly.

Do not remove Physis ocean classes during this transition. `OceanDepthBand`, `OceanCondition`, `PhysisOcean`, and `OceanImmersionState` remain the stable public alpha bridge.

## Non-Goals

Topos should not implement Thalassa gameplay.

Thalassa should not become a general spatial atlas.

This migration should not add conquest, politics, economy, territory ownership, Chronos behavior, or Axis Mundi systems.

## Current State

Status: partially integrated in Thalassa 0.4.0.

Topos Core now provides the first minimal vocabulary foundation and a Minecraft context provider. Thalassa 0.4.0 reads Topos Core for the player's oceanic water context and keeps Physis as the immersion-state publication bridge.
