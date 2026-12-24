package com.example.mobraksasa.mixin;

import com.example.mobraksasa.Scaled;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
import net.minecraft.world.entity.boss.EnderDragonPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderDragonPart.class)
public abstract class EnderDragonPartMixin {
    @Shadow @Final public EnderDragon parentMob;

    @Inject(method = "getDimensions", at = @At("RETURN"), cancellable = true)
    private void mobraksasa$dimensions(Pose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        if (parentMob != null) {
            cir.setReturnValue(cir.getReturnValue().scale(((Scaled) parentMob).mobraksasa$scale()));
        }
    }
}
