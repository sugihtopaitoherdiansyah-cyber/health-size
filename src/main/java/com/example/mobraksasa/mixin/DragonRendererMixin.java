package com.example.mobraksasa.mixin;

import com.example.mobraksasa.Scaled;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EnderDragonRenderer;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderDragonRenderer.class)
public abstract class DragonRendererMixin {
    private static final String RENDER = "render(Lnet/minecraft/world/entity/boss/enderdragon/EnderDragon;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V";

    @Inject(method = RENDER, at = @At("HEAD"))
    private void mobraksasa$push(EnderDragon entity, float yaw, float tick, PoseStack pose, MultiBufferSource buffer, int light, CallbackInfo ci) {
        float s = ((Scaled) entity).mobraksasa$scale();
        pose.pushPose();
        pose.scale(s, s, s);
    }

    @Inject(method = RENDER, at = @At("RETURN"))
    private void mobraksasa$pop(EnderDragon entity, float yaw, float tick, PoseStack pose, MultiBufferSource buffer, int light, CallbackInfo ci) {
        pose.popPose();
    }
}
