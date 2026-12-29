package ru.dreamvisuals.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.dreamvisuals.DreamVisualsClient;
import ru.dreamvisuals.module.modules.HitParticlesModule;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

    // Attack handling is better done via LivingEntity or interaction manager.
    // This is a placeholder for future extensions.
}