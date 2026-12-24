package com.example.mobraksasa.mixin;

import com.example.mobraksasa.Scaled;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// geser posisi hitbox bagian naga sesuai ukurannya
@Mixin(EnderDragon.class)
public abstract class EnderDragonMixin {
    @ModifyVariable(method = "tickPart", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private double mobraksasa$x(double v) { return v * ((Scaled) this).mobraksasa$scale(); }

    @ModifyVariable(method = "tickPart", at = @At("HEAD"), ordinal = 1, argsOnly = true)
    private double mobraksasa$y(double v) { return v * ((Scaled) this).mobraksasa$scale(); }

    @ModifyVariable(method = "tickPart", at = @At("HEAD"), ordinal = 2, argsOnly = true)
    private double mobraksasa$z(double v) { return v * ((Scaled) this).mobraksasa$scale(); }
}
