package com.erju312.cam.init;

import com.erju312.cam.CAMMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class ModFluids {
    private static final ResourceLocation POTION_STILL_TEXTURE = ResourceLocation.fromNamespaceAndPath("create", "fluid/potion_still");
    private static final ResourceLocation POTION_FLOWING_TEXTURE = ResourceLocation.fromNamespaceAndPath("create", "fluid/potion_flow");
    private static final ResourceLocation WATER_STILL_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_still");
    private static final ResourceLocation WATER_FLOWING_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_flow");
    private static final int POISONOUS_ESSENCE_TINT = 0xFF74A685;
    private static final int KOMODO_SPIT_TINT = 0xFFD8DCA0;
    private static final int FISH_OIL_TINT = 0xFFFFD46A;

    public static final DeferredRegister<FluidType> FLUID_TYPES =
        DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, CAMMod.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS =
        DeferredRegister.create(Registries.FLUID, CAMMod.MOD_ID);

    public static final FluidEntry POISONOUS_ESSENCE =
        register("poisonous_essence", POISONOUS_ESSENCE_TINT, POTION_STILL_TEXTURE, POTION_FLOWING_TEXTURE);
    public static final FluidEntry KOMODO_SPIT =
        register("komodo_spit", KOMODO_SPIT_TINT, WATER_STILL_TEXTURE, WATER_FLOWING_TEXTURE);
    public static final FluidEntry FISH_OIL =
        registerFishOil();

    private ModFluids() {
    }

    public static void init(IEventBus modBus) {
        FLUID_TYPES.register(modBus);
        FLUIDS.register(modBus);
    }

    private static FluidEntry register(String name, int tint, ResourceLocation stillTexture, ResourceLocation flowingTexture) {
        DeferredHolder<FluidType, FluidType> fluidType = FLUID_TYPES.register(
            name,
            () -> new ModFluidType(
                FluidType.Properties.create()
                    .descriptionId("fluid.cam." + name)
                    .density(1000)
                    .viscosity(1000),
                stillTexture,
                flowingTexture,
                tint
            )
        );

        BaseFlowingFluid.Properties[] properties = new BaseFlowingFluid.Properties[1];
        DeferredHolder<Fluid, FlowingFluid> source = FLUIDS.register(
            name,
            () -> new BaseFlowingFluid.Source(properties[0])
        );
        DeferredHolder<Fluid, FlowingFluid> flowing = FLUIDS.register(
            "flowing_" + name,
            () -> new BaseFlowingFluid.Flowing(properties[0])
        );
        properties[0] = new BaseFlowingFluid.Properties(fluidType, source, flowing)
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1)
            .tickRate(5);

        return new FluidEntry(fluidType, source, flowing);
    }

    private static FluidEntry registerFishOil() {
        DeferredHolder<FluidType, FluidType> fluidType = FLUID_TYPES.register(
            "fish_oil",
            () -> new ModFluidType(
                FluidType.Properties.create()
                    .descriptionId("fluid.cam.fish_oil")
                    .density(900)
                    .viscosity(1300),
                POTION_STILL_TEXTURE,
                POTION_FLOWING_TEXTURE,
                FISH_OIL_TINT
            )
        );

        BaseFlowingFluid.Properties[] properties = new BaseFlowingFluid.Properties[1];
        DeferredHolder<Fluid, FlowingFluid> source = FLUIDS.register(
            "fish_oil",
            () -> new BaseFlowingFluid.Source(properties[0])
        );
        DeferredHolder<Fluid, FlowingFluid> flowing = FLUIDS.register(
            "flowing_fish_oil",
            () -> new BaseFlowingFluid.Flowing(properties[0])
        );

        properties[0] = new BaseFlowingFluid.Properties(fluidType, source, flowing)
            .slopeFindDistance(4)
            .levelDecreasePerBlock(1)
            .tickRate(5);

        return new FluidEntry(fluidType, source, flowing);
    }

    public static final class ModItems {
        public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, CAMMod.MOD_ID);

        private ModItems() {
        }

        public static void init(IEventBus modBus) {
            ITEMS.register(modBus);
        }
    }

    public static final class ModBlocks {
        public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Registries.BLOCK, CAMMod.MOD_ID);

        private ModBlocks() {
        }

        public static void init(IEventBus modBus) {
            BLOCKS.register(modBus);
        }
    }

    public record FluidEntry(
        DeferredHolder<FluidType, FluidType> type,
        DeferredHolder<Fluid, FlowingFluid> source,
        DeferredHolder<Fluid, FlowingFluid> flowing
    ) {
    }
}
