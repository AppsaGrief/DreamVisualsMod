package ru.dreamvisuals.module.modules;

import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import ru.dreamvisuals.module.Module;

public class JumpCirclesModule extends Module {
    private boolean wasOnGround = true;

    public JumpCirclesModule() {
        super("Jump Circles", "Круги частиц при прыжке");
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;

        boolean onGround = mc.player.isOnGround();

        // Detect jump (was on ground, now not)
        if (wasOnGround && !onGround && mc.player.getVelocity().y > 0.1) {
            spawnJumpCircle();
        }

        wasOnGround = onGround;
    }

    private void spawnJumpCircle() {
        Vec3d pos = mc.player.getPos();
        double y = pos.y + 0.05;

        // Spawn particles in a circle
        int points = 24;
        double radius = 0.6;

        for (int i = 0; i < points; i++) {
            double angle = 2 * Math.PI * i / points;
            double x = pos.x + Math.cos(angle) * radius;
            double z = pos.z + Math.sin(angle) * radius;

            mc.world.addParticle(
                    ParticleTypes.END_ROD,
                    x, y, z,
                    0, 0.02, 0
            );

            // Inner particles
            if (i % 2 == 0) {
                mc.world.addParticle(
                        ParticleTypes.SOUL_FIRE_FLAME,
                        x, y + 0.1, z,
                        0, 0.01, 0
                );
            }
        }
    }
}