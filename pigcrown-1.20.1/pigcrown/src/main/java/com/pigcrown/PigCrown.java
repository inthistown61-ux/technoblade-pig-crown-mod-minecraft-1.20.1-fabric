package com.pigcrown;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.PigEntity;

public class PigCrown implements ModInitializer {
    public static boolean isTechnoblade(Entity entity) {
        return entity instanceof PigEntity && entity.hasCustomName()
                && entity.getCustomName().getString().trim().equalsIgnoreCase("Technoblade");
    }

    @Override
    public void onInitialize() {
        // Returning false cancels the damage, including /kill and the void
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) -> !isTechnoblade(entity));
    }
}
