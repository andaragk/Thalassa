package me.andaragk.thalassa;

import com.mojang.logging.LogUtils;
import me.andaragk.thalassa.config.ThalassaClientConfig;
import me.andaragk.thalassa.config.ThalassaCommonConfig;
import me.andaragk.thalassa.worldgen.ThalassaDensityFunctions;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Thalassa.MOD_ID)
public final class Thalassa {
    public static final String MOD_ID = "thalassa";
    public static final String MOD_NAME = "Thalassa";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Thalassa(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, ThalassaClientConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.COMMON, ThalassaCommonConfig.SPEC);
        modEventBus.addListener(ThalassaDensityFunctions::register);
    }
}
