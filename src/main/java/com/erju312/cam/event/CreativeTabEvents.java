package com.erju312.cam.event;

import com.simibubi.create.AllDataComponents;
import com.simibubi.create.content.equipment.armor.BacktankUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraft.core.registries.BuiltInRegistries;

public final class CreativeTabEvents {
    private static final ResourceKey<CreativeModeTab> CREATE_BASE_TAB =
        ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath("create", "base"));
    private static final ResourceLocation COPPER_BACKTANK = ResourceLocation.fromNamespaceAndPath("create", "copper_backtank");
    private static final ResourceLocation NETHERITE_BACKTANK = ResourceLocation.fromNamespaceAndPath("create", "netherite_backtank");

    private CreativeTabEvents() {
    }

    public static void addRepellentBacktanks(BuildCreativeModeTabContentsEvent event) {
        if (!CREATE_BASE_TAB.equals(event.getTabKey())) {
            return;
        }

        acceptRepellentBacktank(event, COPPER_BACKTANK);
        acceptRepellentBacktank(event, NETHERITE_BACKTANK);
    }

    private static void acceptRepellentBacktank(BuildCreativeModeTabContentsEvent event, ResourceLocation itemId) {
        if (!BuiltInRegistries.ITEM.containsKey(itemId)) {
            return;
        }

        Item item = BuiltInRegistries.ITEM.get(itemId);
        ItemStack stack = new ItemStack(item);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag ->
            tag.putBoolean(BacktankSeagullRepellentHandler.REPELLENT_TAG, true));
        stack.set(AllDataComponents.BACKTANK_AIR, BacktankUtil.maxAir(stack));
        event.accept(stack, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
}
