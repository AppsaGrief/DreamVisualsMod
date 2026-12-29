package ru.dreamvisuals.module.modules;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import ru.dreamvisuals.module.Module;

public class InfoHudModule extends Module {

    public InfoHudModule() {
        super("Info HUD", "Красивый HUD: ник, FPS, пинг + watermark");
    }

    @Override
    public void onHudRender(DrawContext context, float tickDelta) {
        if (mc.player == null || mc.getNetworkHandler() == null) return;

        int x = 8;
        int y = 8;

        // === Background panel ===
        int panelWidth = 140;
        int panelHeight = 68;
        context.fill(x, y, x + panelWidth, y + panelHeight, 0xCC0A0A12);

        // Neon border
        int accent = 0xFF00E5FF;
        context.fill(x, y, x + panelWidth, y + 1, accent);           // top
        context.fill(x, y + panelHeight - 1, x + panelWidth, y + panelHeight, accent); // bottom
        context.fill(x, y, x + 1, y + panelHeight, accent);           // left
        context.fill(x + panelWidth - 1, y, x + panelWidth, y + panelHeight, accent); // right

        // Left accent bar
        context.fill(x + 1, y + 1, x + 4, y + panelHeight - 1, 0xAA00E5FF);

        // === Watermark ===
        context.drawText(mc.textRenderer, "§b§lDreamVisuals", x + 10, y + 5, 0xFFFFFF, true);

        // Separator line
        context.fill(x + 8, y + 17, x + panelWidth - 8, y + 18, 0x4400E5FF);

        // === Nickname ===
        String name = mc.player.getName().getString();
        if (name.length() > 14) name = name.substring(0, 14) + "..";
        context.drawText(mc.textRenderer, "§7" + name, x + 10, y + 22, 0xFFFFFF, true);

        // === FPS ===
        int fps = mc.getCurrentFps();
        String fpsColor = fps >= 100 ? "§a" : (fps >= 60 ? "§e" : "§c");
        context.drawText(mc.textRenderer, "§7FPS §f" + fpsColor + fps, x + 10, y + 36, 0xFFFFFF, true);

        // === Ping ===
        int ping = 0;
        PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        if (entry != null) {
            ping = entry.getLatency();
        }
        String pingColor = ping < 50 ? "§a" : (ping < 100 ? "§e" : "§c");
        context.drawText(mc.textRenderer, "§7PING §f" + pingColor + ping + "ms", x + 10, y + 50, 0xFFFFFF, true);
    }
}