package ru.dreamvisuals.module.modules;

import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;
import ru.dreamvisuals.module.Module;

public class TrailsModule extends Module {
    private int tickCounter = 0;

    public TrailsModule() {
        super("Trails", "След из частиц за игроком при движении");
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;

        // Only when moving
        Vec3d vel = mc.player.getVelocity();
        double speed = Math.sqrt(vel.x * vel.x + vel.z * vel.z);

        if (speed < 0.05) return;

        tickCounter++;
        if (tickCounter % 2 != 0) return; // every 2 ticks

        Vec3d pos = mc.player.getPos();

        // Main trail
        mc.world.addParticle(
                ParticleTypes.END_ROD,
                pos.x, pos.y + 0.1, pos.z,
                0, 0.01, 0
        );

        // Side particles for width
        double offset = 0.25;
        double yaw = Math.toRadians(mc.player.getYaw());

        double ox = Math.cos(yaw) * offset;
        double oz = Math.sin(yaw) * offset;

        mc.world.addParticle(
                ParticleTypes.ENCHANT,
                pos.x + ox, pos.y + 0.15, pos.z + oz,
                0, 0.005, 0
        );
        mc.world.addParticle(
                ParticleTypes.ENCHANT,
                pos.x - ox, pos.y + 0.15, pos.z - oz,
                0, 0.005, 0
        );
    }
}