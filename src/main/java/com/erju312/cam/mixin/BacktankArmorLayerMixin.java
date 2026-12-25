package com.erju312.cam.mixin;

import com.erju312.cam.event.BacktankSeagullRepellentHandler;
import com.erju312.cam.init.ModConfigs;
import com.mojang.blaze3d.vertex.PoseStack;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import net.minecraft.world.level.LevelAccessor;

@Pseudo
@Mixin(targets = "com.simibubi.create.content.equipment.armor.BacktankArmorLayer", remap = false)
public class BacktankArmorLayerMixin {
    private static final float NORMAL_DEGREES_PER_TICK = 2.0F;
    @Redirect(
        method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/createmod/catnip/animation/AnimationTickHolder;getRenderTime(Lnet/minecraft/world/level/LevelAccessor;)F"
        ),
        remap = false
    )
    private float cam$accelerateGearsAfterBurst(LevelAccessor level, PoseStack poseStack,
        MultiBufferSource buffer, int light, LivingEntity entity, float limbSwing,
        float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        float renderTime = AnimationTickHolder.getRenderTime(level);
        if (!ModConfigs.COMMON.gearBurstAnimationEnabled.get()) {
            return renderTime;
        }

        ItemStack backtank = entity.getItemBySlot(EquipmentSlot.CHEST);
        CustomData data = backtank.get(DataComponents.CUSTOM_DATA);
        if (data == null || !data.contains(BacktankSeagullRepellentHandler.GEAR_BURST_TIME_TAG)) {
            return renderTime;
        }
        CompoundTag tag = data.copyTag();

        int burstCount = Math.max(0, tag.getInt(BacktankSeagullRepellentHandler.GEAR_BURST_COUNT_TAG));
        float durationTicks = (float) (ModConfigs.COMMON.gearBurstReturnSeconds.get() * 20.0D);
        float speedMultiplier = ModConfigs.COMMON.gearBurstSpeedMultiplier.get().floatValue();
        float extraDegreesPerTick = NORMAL_DEGREES_PER_TICK * (speedMultiplier - 1.0F);
        float extraDegreesPerBurst = extraDegreesPerTick * durationTicks * 0.5F;
        float elapsed = (entity.level().getGameTime() - tag.getLong(BacktankSeagullRepellentHandler.GEAR_BURST_TIME_TAG))
            + partialTicks;
        float extraDegrees;
        if (elapsed >= durationTicks) {
            extraDegrees = burstCount * extraDegreesPerBurst;
        } else {
            int completedBursts = Math.max(0, burstCount - 1);
            float activeTicks = Math.max(0.0F, elapsed);
            float activeExtra = extraDegreesPerTick
                * (activeTicks - activeTicks * activeTicks / (2.0F * durationTicks));
            extraDegrees = completedBursts * extraDegreesPerBurst + activeExtra;
        }

        return renderTime % 180.0F + (extraDegrees % 360.0F) / NORMAL_DEGREES_PER_TICK;
    }
}
