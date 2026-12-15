package com.pigcrown.mixin;

import com.pigcrown.PigCrown;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PigEntity.class)
public class PigEntityMixin {
    // Lightning would otherwise turn him into a zombified piglin
    @Inject(method = "onStruckByLightning", at = @At("HEAD"), cancellable = true)
    private void pigcrown$ignoreLightning(ServerWorld world, LightningEntity lightning, CallbackInfo ci) {
        if (PigCrown.isTechnoblade((PigEntity) (Object) this)) ci.cancel();
    }
}
