package com.erju312.cam;

import com.erju312.cam.event.CreativeTabEvents;
import com.erju312.cam.init.ModConfigs;
import com.erju312.cam.init.ModFluids;
import com.erju312.cam.init.ModSounds;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;

@Mod(CAMMod.MOD_ID)
public class CAMMod {
    public static final String MOD_ID = "cam";

    public CAMMod(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, ModConfigs.COMMON_SPEC);
        modBus.addListener(CreativeTabEvents::addRepellentBacktanks);
        ModFluids.init(modBus);
        ModFluids.ModItems.init(modBus);
        ModFluids.ModBlocks.init(modBus);
        ModSounds.init(modBus);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
