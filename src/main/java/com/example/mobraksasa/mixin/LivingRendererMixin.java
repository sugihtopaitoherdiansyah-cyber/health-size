package com.example.mobraksasa.mixin;

import com.example.mobraksasa.Scaled;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingRendererMixin {
    private static final String RENDER = "render(Lnet/minecraft/world/entity/LivingEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";

    @Inject(method = RENDER, at = @At("HEAD"))
    private void mobraksasa$push(LivingEntity entity, float yaw, float tick, PoseStack pose, MultiBufferSource buffer, int light, CallbackInfo ci) {
        float s = ((Scaled) entity).mobraksasa$scale();
        pose.pushPose();
        pose.scale(s, s, s);
    }

    @Inject(method = RENDER, at = @At("RETURN"))
    private void mobraksasa$pop(LivingEntity entity, float yaw, float tick, PoseStack pose, MultiBufferSource buffer, int light, CallbackInfo ci) {
        pose.popPose();
    }
}
