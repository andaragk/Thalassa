package me.andaragk.thalassa.client.config;

import me.andaragk.thalassa.Thalassa;
import me.andaragk.thalassa.config.ThalassaClientConfig;
import me.andaragk.thalassa.config.ThalassaCommonConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ThalassaConfigScreen extends Screen {
    private final Screen parent;
    private int page;

    public ThalassaConfigScreen(Screen parent) {
        super(Component.literal(Thalassa.MOD_NAME));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int y = 42;

        if (page == 0) {
            addToggle(center, y, "Immersion", ThalassaClientConfig.enableImmersion, value -> ThalassaClientConfig.setEnableImmersion(value));
            y += 24;
            addToggle(center, y, "Underwater fog", ThalassaClientConfig.enableUnderwaterFog, value -> ThalassaClientConfig.setEnableUnderwaterFog(value));
            y += 24;
            addToggle(center, y, "Underwater sound", ThalassaClientConfig.enableUnderwaterSound, value -> ThalassaClientConfig.setEnableUnderwaterSound(value));
            y += 24;
            addToggle(center, y, "Calm bubbles", ThalassaCommonConfig.enableCalmBubbles, value -> ThalassaCommonConfig.setEnableCalmBubbles(value));
            y += 34;
            addNumber(center, y, "Fog strength", "%.2f".formatted(ThalassaClientConfig.fogStrength), () -> ThalassaClientConfig.setFogStrength(ThalassaClientConfig.fogStrength - 0.1D), () -> ThalassaClientConfig.setFogStrength(ThalassaClientConfig.fogStrength + 0.1D));
        } else if (page == 1) {
            addToggle(center, y, "Surface waves", ThalassaClientConfig.enableSurfaceWaves, value -> ThalassaClientConfig.setEnableSurfaceWaves(value));
            y += 24;
            addNumber(center, y, "Wave height", "%.2f".formatted(ThalassaClientConfig.surfaceWaveHeight), () -> ThalassaClientConfig.setSurfaceWaveHeight(ThalassaClientConfig.surfaceWaveHeight - 0.01D), () -> ThalassaClientConfig.setSurfaceWaveHeight(ThalassaClientConfig.surfaceWaveHeight + 0.01D));
            y += 24;
            addNumber(center, y, "Wave speed", "%.2f".formatted(ThalassaClientConfig.surfaceWaveSpeed), () -> ThalassaClientConfig.setSurfaceWaveSpeed(ThalassaClientConfig.surfaceWaveSpeed - 0.1D), () -> ThalassaClientConfig.setSurfaceWaveSpeed(ThalassaClientConfig.surfaceWaveSpeed + 0.1D));
            y += 24;
            addNumber(center, y, "Wave scale", "%.1f".formatted(ThalassaClientConfig.surfaceWaveScale), () -> ThalassaClientConfig.setSurfaceWaveScale(ThalassaClientConfig.surfaceWaveScale - 1.0D), () -> ThalassaClientConfig.setSurfaceWaveScale(ThalassaClientConfig.surfaceWaveScale + 1.0D));
            y += 24;
            addNumber(center, y, "Wave radius", String.valueOf(ThalassaClientConfig.surfaceWaveRadius), () -> ThalassaClientConfig.setSurfaceWaveRadius(ThalassaClientConfig.surfaceWaveRadius - 2), () -> ThalassaClientConfig.setSurfaceWaveRadius(ThalassaClientConfig.surfaceWaveRadius + 2));
            y += 24;
            addNumber(center, y, "Wave detail", String.valueOf(ThalassaClientConfig.surfaceWaveGridStep), () -> ThalassaClientConfig.setSurfaceWaveGridStep(ThalassaClientConfig.surfaceWaveGridStep - 1), () -> ThalassaClientConfig.setSurfaceWaveGridStep(ThalassaClientConfig.surfaceWaveGridStep + 1));
            y += 24;
            addNumber(center, y, "Wave opacity", "%.2f".formatted(ThalassaClientConfig.surfaceWaveOpacity), () -> ThalassaClientConfig.setSurfaceWaveOpacity(ThalassaClientConfig.surfaceWaveOpacity - 0.05D), () -> ThalassaClientConfig.setSurfaceWaveOpacity(ThalassaClientConfig.surfaceWaveOpacity + 0.05D));
        } else if (page == 2) {
            addToggle(center, y, "True deep oceans", ThalassaCommonConfig.enablePreabyssalAndAbyssalDepth, value -> ThalassaCommonConfig.setEnablePreabyssalAndAbyssalDepth(value));
            y += 24;
            addToggle(center, y, "Abyssal oceans", ThalassaCommonConfig.enableAbyssalOceans, value -> ThalassaCommonConfig.setEnableAbyssalOceans(value));
            y += 24;
            addToggle(center, y, "Hadal trenches", ThalassaCommonConfig.enableHadalTrenches, value -> ThalassaCommonConfig.setEnableHadalTrenches(value));
            y += 34;
            addNumber(center, y, "Deep ocean multiplier", "%.2f".formatted(ThalassaCommonConfig.abyssalDepthMultiplier), () -> ThalassaCommonConfig.setAbyssalDepthMultiplier(ThalassaCommonConfig.abyssalDepthMultiplier - 0.05D), () -> ThalassaCommonConfig.setAbyssalDepthMultiplier(ThalassaCommonConfig.abyssalDepthMultiplier + 0.05D));
            y += 24;
            addNumber(center, y, "Abyssal ocean multiplier", "%.2f".formatted(ThalassaCommonConfig.abyssalOceanDepthMultiplier), () -> ThalassaCommonConfig.setAbyssalOceanDepthMultiplier(ThalassaCommonConfig.abyssalOceanDepthMultiplier - 0.05D), () -> ThalassaCommonConfig.setAbyssalOceanDepthMultiplier(ThalassaCommonConfig.abyssalOceanDepthMultiplier + 0.05D));
            y += 24;
            addNumber(center, y, "Abyssal ocean rarity", ThalassaCommonConfig.abyssalOceanRarityPercent + "%", () -> ThalassaCommonConfig.setAbyssalOceanRarityPercent(ThalassaCommonConfig.abyssalOceanRarityPercent - 1), () -> ThalassaCommonConfig.setAbyssalOceanRarityPercent(ThalassaCommonConfig.abyssalOceanRarityPercent + 1));
        } else if (page == 3) {
            addToggle(center, y, "Large abyssal basins", ThalassaCommonConfig.enableLargeAbyssalBasins, value -> ThalassaCommonConfig.setEnableLargeAbyssalBasins(value));
            y += 24;
            addNumber(center, y, "Abyssal region scale", ThalassaCommonConfig.abyssalRegionScaleBlocks + " blocks", () -> ThalassaCommonConfig.setAbyssalRegionScaleBlocks(ThalassaCommonConfig.abyssalRegionScaleBlocks - 128), () -> ThalassaCommonConfig.setAbyssalRegionScaleBlocks(ThalassaCommonConfig.abyssalRegionScaleBlocks + 128));
            y += 24;
            addNumber(center, y, "Abyssal smoothness", ThalassaCommonConfig.abyssalRegionSmoothnessPercent + "%", () -> ThalassaCommonConfig.setAbyssalRegionSmoothnessPercent(ThalassaCommonConfig.abyssalRegionSmoothnessPercent - 5), () -> ThalassaCommonConfig.setAbyssalRegionSmoothnessPercent(ThalassaCommonConfig.abyssalRegionSmoothnessPercent + 5));
        } else {
            addToggle(center, y, "Depth debug log", ThalassaClientConfig.enableDepthDebugLog, value -> ThalassaClientConfig.setEnableDepthDebugLog(value));
            y += 24;
            addToggle(center, y, "Shader diagnostics", ThalassaClientConfig.enableShaderDiagnosticOverlay, value -> ThalassaClientConfig.setEnableShaderDiagnosticOverlay(value));
            y += 24;
            addNumber(center, y, "Depth update ticks", String.valueOf(ThalassaClientConfig.depthUpdateIntervalTicks), () -> ThalassaClientConfig.setDepthUpdateIntervalTicks(ThalassaClientConfig.depthUpdateIntervalTicks - 1), () -> ThalassaClientConfig.setDepthUpdateIntervalTicks(ThalassaClientConfig.depthUpdateIntervalTicks + 1));
            y += 24;
            addNumber(center, y, "Surface search distance", String.valueOf(ThalassaClientConfig.maxSurfaceSearchDistance), () -> ThalassaClientConfig.setMaxSurfaceSearchDistance(ThalassaClientConfig.maxSurfaceSearchDistance - 8), () -> ThalassaClientConfig.setMaxSurfaceSearchDistance(ThalassaClientConfig.maxSurfaceSearchDistance + 8));
            y += 34;
            addNumber(center, y, "Abyssal floor Y", String.valueOf(ThalassaCommonConfig.abyssalFloorY), () -> ThalassaCommonConfig.setAbyssalFloorY(ThalassaCommonConfig.abyssalFloorY - 1), () -> ThalassaCommonConfig.setAbyssalFloorY(ThalassaCommonConfig.abyssalFloorY + 1));
            y += 24;
            addNumber(center, y, "Hadal floor Y", String.valueOf(ThalassaCommonConfig.hadalFloorY), () -> ThalassaCommonConfig.setHadalFloorY(ThalassaCommonConfig.hadalFloorY - 1), () -> ThalassaCommonConfig.setHadalFloorY(ThalassaCommonConfig.hadalFloorY + 1));
            y += 24;
            addNumber(center, y, "Abyssal chance", ThalassaCommonConfig.abyssalChancePercent + "%", () -> ThalassaCommonConfig.setAbyssalChancePercent(ThalassaCommonConfig.abyssalChancePercent - 1), () -> ThalassaCommonConfig.setAbyssalChancePercent(ThalassaCommonConfig.abyssalChancePercent + 1));
            y += 24;
            addNumber(center, y, "Hadal chance", ThalassaCommonConfig.hadalChancePercent + "%", () -> ThalassaCommonConfig.setHadalChancePercent(ThalassaCommonConfig.hadalChancePercent - 1), () -> ThalassaCommonConfig.setHadalChancePercent(ThalassaCommonConfig.hadalChancePercent + 1));
        }

        addNavigation(center);
    }

    private void addNavigation(int center) {
        int y = this.height - 30;
        this.addRenderableWidget(Button.builder(Component.literal("<"), button -> {
            page = Math.max(0, page - 1);
            rebuildWidgets();
        }).bounds(center - 155, y, 36, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal(pageLabel()), button -> {
        }).bounds(center - 115, y, 110, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal(">"), button -> {
            page = Math.min(4, page + 1);
            rebuildWidgets();
        }).bounds(center - 1, y, 36, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Done"), button -> saveAndClose())
                .bounds(center + 45, y, 110, 20)
                .build());
    }

    private void addToggle(int center, int y, String label, boolean value, BooleanSetter setter) {
        this.addRenderableWidget(Button.builder(toggleText(label, value), button -> {
            setter.set(!value);
            rebuildWidgets();
        }).bounds(center - 155, y, 310, 20).build());
    }

    private void addNumber(int center, int y, String label, String value, Runnable decrement, Runnable increment) {
        this.addRenderableWidget(Button.builder(Component.literal("-"), button -> {
            decrement.run();
            rebuildWidgets();
        }).bounds(center - 155, y, 24, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal(label + ": " + value), button -> {
        }).bounds(center - 127, y, 254, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("+"), button -> {
            increment.run();
            rebuildWidgets();
        }).bounds(center + 131, y, 24, 20).build());
    }

    private Component toggleText(String label, boolean value) {
        return Component.literal(label + ": " + (value ? "ON" : "OFF"));
    }

    private String pageLabel() {
        return switch (page) {
            case 0 -> "Immersion 1/5";
            case 1 -> "Surface 2/5";
            case 2 -> "Worldgen 3/5";
            case 3 -> "Abyssal 4/5";
            default -> "Advanced 5/5";
        };
    }

    private String pageHint() {
        return page == 2 || page == 3 ? "Worldgen changes affect newly generated chunks." : "";
    }

    private void saveAndClose() {
        ThalassaClientConfig.save();
        ThalassaCommonConfig.save();
        this.minecraft.setScreen(parent);
    }

    @Override
    public void onClose() {
        saveAndClose();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
        graphics.drawCenteredString(this.font, Component.literal(pageHint()), this.width / 2, 28, 0xA0A0A0);
    }

    private interface BooleanSetter {
        void set(boolean value);
    }
}
