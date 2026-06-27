package me.andaragk.thalassa.client.surface;

import me.andaragk.thalassa.config.ThalassaClientConfig;

public final class ProceduralWaveField {
    private ProceduralWaveField() {
    }

    public static float height(OceanSurfaceSample sample, float x, float z, float time) {
        float baseHeight = (float) ThalassaClientConfig.surfaceWaveHeight * sample.waveStrength();
        float scale = (float) ThalassaClientConfig.surfaceWaveScale;
        float dirX = sample.directionX();
        float dirZ = sample.directionZ();
        float sideX = -dirZ;
        float sideZ = dirX;

        float towardShore = x * dirX + z * dirZ;
        float alongShore = x * sideX + z * sideZ;
        float swell = (float) Math.sin(towardShore / scale + time * 0.105F) * 0.58F;
        float chop = (float) Math.sin((towardShore * 0.65F + alongShore * 0.35F) / (scale * 0.55F) + time * 0.18F) * 0.27F;
        float cross = (float) Math.sin((x * 0.41F - z * 0.73F) / (scale * 0.9F) + time * 0.075F) * 0.15F;
        float offshore = smoothstep(clamp01((sample.waveStrength() - 0.85F) / 1.05F));
        float longSwell = (float) Math.sin(towardShore / (scale * 1.85F) + time * 0.055F) * 0.45F * offshore;

        return (swell + chop + cross + longSwell) * baseHeight;
    }

    private static float smoothstep(float value) {
        return value * value * (3.0F - 2.0F * value);
    }

    private static float clamp01(float value) {
        return Math.max(0.0F, Math.min(1.0F, value));
    }
}
