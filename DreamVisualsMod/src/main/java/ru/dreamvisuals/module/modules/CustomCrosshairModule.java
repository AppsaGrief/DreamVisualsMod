package ru.dreamvisuals.module.modules;

import net.minecraft.client.gui.DrawContext;
import ru.dreamvisuals.module.Module;

public class CustomCrosshairModule extends Module {

    public CustomCrosshairModule() {
        super("Custom Crosshair", "Кастомный прицел в стиле Pulse");
    }

    @Override
    public void onHudRender(DrawContext context, float tickDelta) {
        int cx = mc.getWindow().getScaledWidth() / 2;
        int cy = mc.getWindow().getScaledHeight() / 2;

        int color = 0xFF00E5FF; // cyan like Pulse
        int gap = 3;
        int length = 6;
        int thickness = 1;

        // Horizontal left
        context.fill(cx - gap - length, cy - thickness, cx - gap, cy + thickness + 1, color);
        // Horizontal right
        context.fill(cx + gap, cy - thickness, cx + gap + length, cy + thickness + 1, color);
        // Vertical top
        context.fill(cx - thickness, cy - gap - length, cx + thickness + 1, cy - gap, color);
        // Vertical bottom
        context.fill(cx - thickness, cy + gap, cx + thickness + 1, cy + gap + length, color);

        // Center dot
        context.fill(cx - 1, cy - 1, cx + 2, cy + 2, color);
    }
}