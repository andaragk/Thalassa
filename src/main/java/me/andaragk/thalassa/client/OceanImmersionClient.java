package me.andaragk.thalassa.client;

import me.andaragk.thalassa.Thalassa;
import me.andaragk.thalassa.client.depth.DepthZone;
import me.andaragk.thalassa.client.depth.WaterDepthAnalyzer;
import me.andaragk.thalassa.client.depth.WaterDepthState;
import me.andaragk.thalassa.config.ThalassaClientConfig;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = Thalassa.MOD_ID, value = Dist.CLIENT)
public final class OceanImmersionClient {
    private static WaterDepthState waterDepthState = WaterDepthState.DRY;
    private static DepthZone lastLoggedZone = DepthZone.SURFACE;
    private static int ticksUntilUpdate;

    private OceanImmersionClient() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (!ThalassaClientConfig.enableImmersion) {
            waterDepthState = WaterDepthState.DRY;
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        boolean isCurrentlyUnderwater = minecraft.player != null && minecraft.player.isEyeInFluid(net.minecraft.tags.FluidTags.WATER);
        if (isCurrentlyUnderwater != waterDepthState.underwater()) {
            refresh(minecraft);
            ticksUntilUpdate = ThalassaClientConfig.depthUpdateIntervalTicks;
            return;
        }

        if (ticksUntilUpdate-- > 0) {
            return;
        }

        ticksUntilUpdate = ThalassaClientConfig.depthUpdateIntervalTicks;
        refresh(minecraft);
    }

    public static WaterDepthState refreshNow() {
        Minecraft minecraft = Minecraft.getInstance();
        refresh(minecraft);
        return waterDepthState;
    }

    private static void refresh(Minecraft minecraft) {
        waterDepthState = WaterDepthAnalyzer.analyze(minecraft.player);
        if (ThalassaClientConfig.enableDepthDebugLog && waterDepthState.zone() != lastLoggedZone) {
            lastLoggedZone = waterDepthState.zone();
            Thalassa.LOGGER.info("Ocean depth zone: {} ({} blocks below surface)", waterDepthState.zone().id(), waterDepthState.depth());
        }
    }

    public static WaterDepthState waterDepthState() {
        return waterDepthState;
    }
}
