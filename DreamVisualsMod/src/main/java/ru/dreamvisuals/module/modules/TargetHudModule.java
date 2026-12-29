package ru.dreamvisuals.module.modules;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import ru.dreamvisuals.module.Module;

public class TargetHudModule extends Module {
    private LivingEntity target;
    private long lastSeen = 0;

    public TargetHudModule() {
        super("Target HUD", "Отображает HP, броню и ник цели");
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) {
            target = null;
            return;
        }

        HitResult hit = mc.crosshairTarget;
        if (hit != null && hit.getType() == HitResult.Type.ENTITY) {
            Entity entity = ((EntityHitResult) hit).getEntity();
            if (entity instanceof LivingEntity living && entity != mc.player) {
                target = living;
                lastSeen = System.currentTimeMillis();
            }
        }

        // Hide after 2 seconds without looking
        if (target != null && System.currentTimeMillis() - lastSeen > 2000) {
            target = null;
        }
    }

    @Override
    public void onHudRender(DrawContext context, float tickDelta) {
        if (target == null || !target.isAlive()) return;

        int screenWidth = mc.getWindow().getScaledWidth();
        int screenHeight = mc.getWindow().getScaledHeight();

        int boxWidth = 140;
        int boxHeight = 50;
        int x = screenWidth / 2 - boxWidth / 2;
        int y = screenHeight / 2 + 40;

        // Background
        context.fill(x, y, x + boxWidth, y + boxHeight, 0xAA000000);
        // Border
        context.fill(x, y, x + boxWidth, y + 1, 0xFF00E5FF); // top
        context.fill(x, y + boxHeight - 1, x + boxWidth, y + boxHeight, 0xFF00E5FF); // bottom
        context.fill(x, y, x + 1, y + boxHeight, 0xFF00E5FF); // left
        context.fill(x + boxWidth - 1, y, x + boxWidth, y + boxHeight, 0xFF00E5FF); // right

        // Name
        String name = target.getName().getString();
        if (name.length() > 16) name = name.substring(0, 16) + "...";
        context.drawText(mc.textRenderer, name, x + 6, y + 5, 0xFFFFFF, true);

        // Health bar
        float health = target.getHealth();
        float maxHealth = target.getMaxHealth();
        float ratio = MathHelper.clamp(health / maxHealth, 0f, 1f);

        int barX = x + 6;
        int barY = y + 20;
        int barW = boxWidth - 12;
        int barH = 8;

        // Background bar
        context.fill(barX, barY, barX + barW, barY + barH, 0xFF333333);
        // Health fill
        int healthColor = ratio > 0.5f ? 0xFF00FF88 : (ratio > 0.25f ? 0xFFFFAA00 : 0xFFFF3333);
        context.fill(barX, barY, barX + (int) (barW * ratio), barY + barH, healthColor);

        // Health text
        String hpText = String.format("%.1f / %.1f", health, maxHealth);
        context.drawText(mc.textRenderer, hpText, x + 6, y + 32, 0xCCCCCC, true);

        // Distance
        if (mc.player != null) {
            double dist = mc.player.distanceTo(target);
            String distText = String.format("%.1fm", dist);
            int distWidth = mc.textRenderer.getWidth(distText);
            context.drawText(mc.textRenderer, distText, x + boxWidth - 6 - distWidth, y + 32, 0xAAAAAA, true);
        }
    }
}