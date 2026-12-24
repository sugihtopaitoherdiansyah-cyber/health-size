package com.example.mobraksasa.mixin;

import com.example.mobraksasa.Scaled;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.EnderDragonPart;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements Scaled {
    @Unique private float mobraksasa$value = 1.0F;

    @Override
    public float mobraksasa$scale() { return mobraksasa$value; }

    @Inject(method = "tick", at = @At("TAIL"))
    private void mobraksasa$tick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (!(self instanceof Mob) || !self.isAlive()) return;

        // UKURAN: angka 0.2F = ukuran paling kecil
        float ratio = self.getHealth() / self.getMaxHealth();
        float full = self.getMaxHealth() <= 8F ? 1F // 4 hati ke bawah: normal saat penuh
                : Math.max(self.getMaxHealth() / 10F, 3F / self.getType().getHeight());
        float target = self instanceof EnderDragon
                ? Mth.clamp(self.getHealth() / 40F, 0.3F, 5F)
                : Mth.clamp(full * ratio, 0.2F, 10F);

        if (Math.abs(target - mobraksasa$value) > 0.01F) {
            mobraksasa$value = target;
            self.refreshDimensions();
            if (self instanceof EnderDragon dragon) {
                for (EnderDragonPart part : dragon.getSubEntities()) part.refreshDimensions();
            }
        }

        // HANCURKAN BLOK: tiap 10 tick, langsung hancur
        if (self.level().isClientSide) return;

        if (self.tickCount % 10 != 0 || mobraksasa$value < 1.5F) return;
        if (!self.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) return;

        // hanya 4 mob ini yang boleh menghancurkan blok
        EntityType<?> type = self.getType();
        if (type != EntityType.WARDEN && type != EntityType.WITHER
                && type != EntityType.IRON_GOLEM && type != EntityType.ELDER_GUARDIAN) return;

        AABB box = self.getBoundingBox().inflate(0.5);
        int broken = 0;
        // mulai sedikit di atas kaki supaya tanah pijakan tidak digali
        for (BlockPos pos : BlockPos.betweenClosed(
                Mth.floor(box.minX), Mth.floor(self.getY() + 1.0), Mth.floor(box.minZ),
                Mth.floor(box.maxX), Mth.floor(box.maxY), Mth.floor(box.maxZ))) {
            if (!mobraksasa$canBreak(self, pos)) continue;
            self.level().destroyBlock(pos, false, self);
            if (++broken >= 40) break;
        }
    }

    // lewati udara, bedrock, obsidian, chest dan blok berisi data lain
    @Unique
    private boolean mobraksasa$canBreak(LivingEntity self, BlockPos pos) {
        BlockState state = self.level().getBlockState(pos);
        float hardness = state.getDestroySpeed(self.level(), pos);
        return !state.isAir() && !state.hasBlockEntity() && hardness >= 0 && hardness < 50;
    }

    @Inject(method = "getDimensions", at = @At("RETURN"), cancellable = true)
    private void mobraksasa$dimensions(Pose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        if (mobraksasa$value != 1.0F) {
            cir.setReturnValue(cir.getReturnValue().scale(mobraksasa$value));
        }
    }
}
