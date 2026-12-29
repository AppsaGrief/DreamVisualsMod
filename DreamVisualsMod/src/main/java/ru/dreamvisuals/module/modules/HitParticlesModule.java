package ru.dreamvisuals.module.modules;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import ru.dreamvisuals.module.Module;

public class HitParticlesModule extends Module {

    public HitParticlesModule() {
        super("Hit Particles", "Кастомные частицы при ударе по сущности");
    }

    /**
     * Call this from mixin when player attacks an entity
     */
    public void onAttack(Entity target) {
        if (!isEnabled() || mc.world == null || target == null) return;

        Vec3d pos = target.getPos().add(0, target.getHeight() * 0.5, 0);

        boolean isCrit = mc.player != null && mc.player.fallDistance > 0.0F
                && !mc.player.isOnGround()
                && !mc.player.isClimbing()
                && !mc.player.isTouchingWater()
                && !mc.player.hasStatusEffect(net.minecraft.entity.effect.StatusEffects.BLINDNESS)
                && !mc.player.hasVehicle()
                && target instanceof LivingEntity;

        // Spawn particles
        int count = isCrit ? 18 : 10;
        for (int i = 0; i < count; i++) {
            double ox = (mc.world.random.nextDouble() - 0.5) * 0.8;
            double oy = (mc.world.random.nextDouble() - 0.5) * 0.8;
            double oz = (mc.world.random.nextDouble() - 0.5) * 0.8;

            if (isCrit) {
                // Critical - red/soul
                mc.world.addParticle(
                        ParticleTypes.CRIT,
                        pos.x + ox, pos.y + oy, pos.z + oz,
                        ox * 0.3, oy * 0.3, oz * 0.3
                );
                mc.world.addParticle(
                        ParticleTypes.SOUL_FIRE_FLAME,
                        pos.x + ox * 0.5, pos.y + oy * 0.5, pos.z + oz * 0.5,
                        0, 0.05, 0
                );
            } else {
                // Normal - gold/end rod
                mc.world.addParticle(
                        ParticleTypes.END_ROD,
                        pos.x + ox, pos.y + oy, pos.z + oz,
                        0, 0.02, 0
                );
                mc.world.addParticle(
                        ParticleTypes.CRIT,
                        pos.x + ox * 0.6, pos.y + oy * 0.6, pos.z + oz * 0.6,
                        ox * 0.2, oy * 0.2, oz * 0.2
                );
            }
        }
    }
}