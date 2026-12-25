package com.erju312.cam.mixin;

import com.erju312.cam.init.ModConfigs;
import com.github.alexthe666.alexsmobs.entity.EntityCrow;
import com.simibubi.create.content.logistics.filter.FilterItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "com.github.alexthe666.alexsmobs.entity.EntityCrow$AIDepositChests$1", remap = false)
public class CrowAIDepositChestsPredicateMixin {
    @Shadow(remap = false)
    @Final
    private EntityCrow val$this$0;

    @Inject(method = "apply(Lnet/minecraft/world/entity/decoration/ItemFrame;)Z", at = @At("RETURN"), cancellable = true, remap = false)
    private void cam$allowCreateFiltersOnFrames(ItemFrame frame, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() || !ModConfigs.COMMON.crowCreateFiltersEnabled.get()) {
            return;
        }

        ItemStack filter = frame.getItem();
        ItemStack held = val$this$0.getMainHandItem();
        if (filter.isEmpty() || held.isEmpty()) {
            return;
        }

        FilterItemStack filterStack = FilterItemStack.of(filter);
        if (!filterStack.isFilterItem() || !filterStack.test(frame.level(), held)) {
            return;
        }

        BlockPos containerPos = frame.getPos().relative(frame.getDirection().getOpposite());
        BlockEntity blockEntity = frame.level().getBlockEntity(containerPos);
        if (blockEntity == null || frame.level().getCapability(Capabilities.ItemHandler.BLOCK,
            containerPos, frame.getDirection()) == null) {
            return;
        }

        cir.setReturnValue(true);
    }
}
