package com.drehverschluss.apothic_accessories_fix;

import com.drehverschluss.apothic_accessories_fix.slots.AccessoryItems;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod("apothic_accessories_fix")
public class ApothicAccessoriesFix {
    public static final String MODID = "apothic_accessories_fix";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ApothicAccessoriesFix(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modEventBus.addListener(ApothicAccessoriesFix::onLoadComplete);
    }

    private static void onLoadComplete(FMLLoadCompleteEvent event) {
        event.enqueueWork(() -> {
            AccessoryItems.init();
            AttributeFixes.init();
            // Apotheosis adds its own LOW listener during common setup. Listeners of the same priority run in the order
            // they were added, so adding this one later makes it run right after the one of Apotheosis.
            NeoForge.EVENT_BUS.addListener(EventPriority.LOW, AccessoryEffects::onIncomingDamage);
        });
    }
}
