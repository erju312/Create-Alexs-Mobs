package com.erju312.cam.client.event;

import com.erju312.cam.CAMMod;
import com.erju312.cam.init.ModFluids;
import com.erju312.cam.init.ModFluidType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = CAMMod.MOD_ID, value = Dist.CLIENT)
public final class FluidRenderEvents {
    private FluidRenderEvents() {
    }

    @SubscribeEvent
    public static void registerFluidExtensions(RegisterClientExtensionsEvent event) {
        for (var entry : ModFluids.FLUID_TYPES.getEntries()) {
            if (entry.get() instanceof ModFluidType fluid) {
                event.registerFluidType(new IClientFluidTypeExtensions() {
                    @Override
                    public ResourceLocation getStillTexture() {
                        return fluid.stillTexture();
                    }

                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return fluid.flowingTexture();
                    }

                    @Override
                    public int getTintColor() {
                        return fluid.tintColor();
                    }
                }, fluid);
            }
        }
    }
}
