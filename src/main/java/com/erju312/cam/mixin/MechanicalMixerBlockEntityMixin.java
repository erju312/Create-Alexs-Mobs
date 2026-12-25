package com.erju312.cam.mixin;

import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Set;

@Pseudo
@Mixin(targets = "com.simibubi.create.content.kinetics.mixer.MechanicalMixerBlockEntity", remap = false)
public class MechanicalMixerBlockEntityMixin {
    private static final Set<ResourceLocation> BLOCKED_AUTOMATIC_MIXER_OUTPUTS = Set.of(
        ResourceLocation.fromNamespaceAndPath("alexsmobs", "animal_dictionary"),
        ResourceLocation.fromNamespaceAndPath("alexsmobs", "komodo_spit_bottle"),
        ResourceLocation.fromNamespaceAndPath("alexsmobs", "fish_oil")
    );

    @Inject(method = "matchStaticFilters", at = @At("HEAD"), cancellable = true, remap = false)
    private void cam$skipBlockedShapelessOutputsInMixer(RecipeHolder<? extends Recipe<?>> holder,
        CallbackInfoReturnable<Boolean> cir) {
        Recipe<?> recipe = holder.value();
        if (!(recipe instanceof CraftingRecipe) || recipe instanceof ShapedRecipe) {
            return;
        }

        ItemStack result = recipe.getResultItem(RegistryAccess.EMPTY);
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(result.getItem());
        if (BLOCKED_AUTOMATIC_MIXER_OUTPUTS.contains(itemId)) {
            cir.setReturnValue(false);
        }
    }
}
