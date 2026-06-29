package me.andaragk.thalassa.client.depth;

import me.andaragk.topos.api.context.Topos;
import me.andaragk.topos.api.context.ToposContext;
import me.andaragk.topos.api.liquid.LiquidType;
import me.andaragk.topos.api.liquid.WaterBodyType;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.player.Player;

public final class WaterDepthAnalyzer {
    private WaterDepthAnalyzer() {
    }

    public static WaterDepthState analyze(Player player) {
        if (player == null || player.level() == null || !player.isEyeInFluid(FluidTags.WATER)) {
            return WaterDepthState.DRY;
        }

        BlockPos eyePos = BlockPos.containing(player.getX(), player.getEyeY(), player.getZ());
        ToposContext context = Topos.contextAt(player.level(), eyePos);
        if (context.liquidContext().type() != LiquidType.WATER || context.liquidContext().waterBodyType() != WaterBodyType.OCEANIC) {
            return WaterDepthState.DRY;
        }

        int eyeY = eyePos.getY();
        int surfaceY = context.liquidContext().waterSurfaceY().orElse(eyeY);
        int depth = context.liquidContext().depthBelowWaterSurface().orElse(Math.max(0, surfaceY - eyeY));
        DepthZone zone = context.depthBand()
                .map(band -> zoneFromToposBand(band.name(), depth))
                .orElseGet(() -> DepthZone.fromDepth(depth));

        return new WaterDepthState(true, surfaceY, eyeY, depth, zone);
    }

    private static DepthZone zoneFromToposBand(String bandName, int depth) {
        return switch (bandName) {
            case "surface" -> DepthZone.SURFACE;
            case "littoral_epipelagic" -> DepthZone.LITTORAL;
            case "mesopelagic_bathyal" -> DepthZone.BATHYAL;
            case "bathypelagic_midnight" -> DepthZone.MIDNIGHT;
            case "abyssopelagic" -> DepthZone.ABYSSAL;
            case "hadal" -> DepthZone.HADAL;
            default -> DepthZone.fromDepth(depth);
        };
    }
}
