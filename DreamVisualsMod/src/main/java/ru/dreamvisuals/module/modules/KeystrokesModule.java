package ru.dreamvisuals.module.modules;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import ru.dreamvisuals.module.Module;

public class KeystrokesModule extends Module {

    public KeystrokesModule() {
        super("Keystrokes", "Отображение WASD + кнопок мыши");
    }

    @Override
    public void onHudRender(DrawContext context, float tickDelta) {
        if (mc.player == null) return;

        // Place on the right side so it doesn't overlap Info HUD
        int size = 22;
        int gap = 3;
        int x = mc.getWindow().getScaledWidth() - (3 * size + 2 * gap) - 12;
        int y = 10;

        // W
        drawKey(context, x + size + gap, y, size, "W", mc.options.forwardKey);
        // A S D
        drawKey(context, x, y + size + gap, size, "A", mc.options.leftKey);
        drawKey(context, x + size + gap, y + size + gap, size, "S", mc.options.backKey);
        drawKey(context, x + 2 * (size + gap), y + size + gap, size, "D", mc.options.rightKey);

        // LMB RMB
        int mouseY = y + 2 * (size + gap);
        drawKey(context, x, mouseY, size + gap / 2 + size / 2, "LMB", mc.options.attackKey);
        drawKey(context, x + size + gap + size / 2 + 1, mouseY, size + gap / 2 + size / 2, "RMB", mc.options.useKey);

        // Space
        drawKey(context, x, mouseY + size + gap, 3 * size + 2 * gap, "SPACE", mc.options.jumpKey);
    }

    private void drawKey(DrawContext context, int x, int y, int w, String label, KeyBinding key) {
        boolean pressed = key.isPressed();

        int bg = pressed ? 0xAA00E5FF : 0xAA111111;
        int border = pressed ? 0xFF00E5FF : 0xFF444444;
        int textColor = pressed ? 0xFFFFFF : 0xAAAAAA;

        // Background
        context.fill(x, y, x + w, y + 22, bg);
        // Border
        context.fill(x, y, x + w, y + 1, border);
        context.fill(x, y + 21, x + w, y + 22, border);
        context.fill(x, y, x + 1, y + 22, border);
        context.fill(x + w - 1, y, x + w, y + 22, border);

        // Text centered
        int textWidth = mc.textRenderer.getWidth(label);
        context.drawText(mc.textRenderer, label, x + (w - textWidth) / 2, y + 7, textColor, true);
    }
}