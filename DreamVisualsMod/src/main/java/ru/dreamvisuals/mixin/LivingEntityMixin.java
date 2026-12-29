package ru.dreamvisuals.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.dreamvisuals.DreamVisualsClient;
import ru.dreamvisuals.module.Module;
import ru.dreamvisuals.module.modules.HitParticlesModule;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "damage", at = @At("HEAD"))
    private void onDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        Entity attacker = source.getAttacker();
        if (attacker instanceof PlayerEntity && DreamVisualsClient.moduleManager != null) {
            Module module = DreamVisualsClient.moduleManager.getModule("Hit Particles");
            if (module instanceof HitParticlesModule hitParticles && hitParticles.isEnabled()) {
                hitParticles.onAttack((Entity) (Object) this);
            }
        }
    }
}