package ru.dreamvisuals.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import ru.dreamvisuals.DreamVisualsClient;
import ru.dreamvisuals.module.Module;
import ru.dreamvisuals.module.modules.AutoCommandModule;

import java.util.List;

public class ClickGuiScreen extends Screen {

    private static final int PANEL_WIDTH = 200;
    private static final int MODULE_HEIGHT = 22;
    private static final int HEADER_HEIGHT = 28;

    public ClickGuiScreen() {
        super(Text.literal("DreamVisuals"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x88000000);

        List<Module> modules = DreamVisualsClient.moduleManager.getModules();

        int panelX = 40;
        int panelY = 40;
        int panelHeight = HEADER_HEIGHT + modules.size() * MODULE_HEIGHT + 10;

        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + panelHeight, 0xEE0A0A12);
        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + HEADER_HEIGHT, 0xFF0D1B2A);
        context.fill(panelX, panelY + HEADER_HEIGHT - 2, panelX + PANEL_WIDTH, panelY + HEADER_HEIGHT, 0xFF00E5FF);

        context.drawText(this.textRenderer, "§6§lDream§f§lVisuals", panelX + 10, panelY + 9, 0xFFFFFF, true);

        int y = panelY + HEADER_HEIGHT + 4;
        for (Module module : modules) {
            boolean hovered = mouseX >= panelX + 4 && mouseX <= panelX + PANEL_WIDTH - 4
                    && mouseY >= y && mouseY <= y + MODULE_HEIGHT - 2;

            int bg = module.isEnabled()
                    ? (hovered ? 0xAA00C4D4 : 0x8800A8B8)
                    : (hovered ? 0xAA1A1A2E : 0x66111122);

            context.fill(panelX + 4, y, panelX + PANEL_WIDTH - 4, y + MODULE_HEIGHT - 2, bg);

            int accent = module.isEnabled() ? 0xFF00E5FF : 0xFF444466;
            context.fill(panelX + 4, y, panelX + 7, y + MODULE_HEIGHT - 2, accent);

            String name = module.getName();
            int color = module.isEnabled() ? 0xFFFFFFFF : 0xFFAAAAAA;
            context.drawText(this.textRenderer, name, panelX + 14, y + 6, color, false);

            String status = module.isEnabled() ? "§aON" : "§7OFF";
            int statusWidth = this.textRenderer.getWidth(status);
            context.drawText(this.textRenderer, status, panelX + PANEL_WIDTH - 10 - statusWidth, y + 6, 0xFFFFFF, false);

            y += MODULE_HEIGHT;
        }

        context.drawText(this.textRenderer, "§7Insert — close | LMB — toggle | RMB — settings", panelX, panelY + panelHeight + 8, 0xAAAAAA, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        List<Module> modules = DreamVisualsClient.moduleManager.getModules();
        int panelX = 40;
        int panelY = 40;
        int y = panelY + HEADER_HEIGHT + 4;

        for (Module module : modules) {
            if (mouseX >= panelX + 4 && mouseX <= panelX + PANEL_WIDTH - 4
                    && mouseY >= y && mouseY <= y + MODULE_HEIGHT - 2) {

                if (button == 0) {
                    module.toggle();
                    return true;
                }
                if (button == 1) {
                    // Right click — settings
                    if (module instanceof AutoCommandModule autoCmd) {
                        this.client.setScreen(new AutoCommandScreen(this, autoCmd));
                        return true;
                    }
                }
            }
            y += MODULE_HEIGHT;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
