package me.andaragk.thalassa.client.config;

import me.andaragk.thalassa.Thalassa;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@EventBusSubscriber(modid = Thalassa.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ThalassaConfigScreenRegistration {
    private ThalassaConfigScreenRegistration() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        IConfigScreenFactory factory = (modContainer, parent) -> new ThalassaConfigScreen(parent);
        ModList.get().getModContainerById(Thalassa.MOD_ID)
                .ifPresent(container -> container.registerExtensionPoint(IConfigScreenFactory.class, factory));
    }
}
