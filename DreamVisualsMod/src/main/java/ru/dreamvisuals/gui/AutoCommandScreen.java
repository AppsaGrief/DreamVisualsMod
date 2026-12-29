package ru.dreamvisuals.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import ru.dreamvisuals.module.modules.AutoCommandModule;

public class AutoCommandScreen extends Screen {
    private final Screen parent;
    private final AutoCommandModule module;
    private TextFieldWidget commandField;
    private TextFieldWidget delayField;
    private int listScroll = 0;

    public AutoCommandScreen(Screen parent, AutoCommandModule module) {
        super(Text.literal("AutoCommand Settings"));
        this.parent = parent;
        this.module = module;
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int top = 40;

        commandField = new TextFieldWidget(this.textRenderer, cx - 140, top, 200, 20, Text.literal("Command"));
        commandField.setMaxLength(256);
        commandField.setPlaceholder(Text.literal("/fix all"));
        this.addSelectableChild(commandField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("+ Add"), b -> {
            String text = commandField.getText();
            if (text != null && !text.isBlank()) {
                module.addCommand(text);
                commandField.setText("");
            }
        }).dimensions(cx + 70, top, 60, 20).build());

        delayField = new TextFieldWidget(this.textRenderer, cx - 140, top + 30, 60, 20, Text.literal("Delay"));
        delayField.setText(String.valueOf(module.getDelaySeconds()));
        delayField.setMaxLength(5);
        this.addSelectableChild(delayField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Set delay (sec)"), b -> {
            try {
                int sec = Integer.parseInt(delayField.getText().trim());
                module.setDelaySeconds(sec);
                delayField.setText(String.valueOf(module.getDelaySeconds()));
            } catch (NumberFormatException ignored) {
                delayField.setText(String.valueOf(module.getDelaySeconds()));
            }
        }).dimensions(cx - 70, top + 30, 120, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> {
            this.client.setScreen(parent);
        }).dimensions(cx - 50, this.height - 30, 100, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, "§bAutoCommand Settings", this.width / 2, 12, 0xFFFFFF);
        context.drawText(this.textRenderer, "§7Command:", this.width / 2 - 140, 28, 0xAAAAAA, false);
        context.drawText(this.textRenderer, "§7Delay (seconds):", this.width / 2 - 140, 58, 0xAAAAAA, false);

        commandField.render(context, mouseX, mouseY, delta);
        delayField.render(context, mouseX, mouseY, delta);

        int y = 100;
        context.drawText(this.textRenderer, "§bCommands list (click to remove):", this.width / 2 - 140, y - 14, 0xFFFFFF, false);

        var cmds = module.getCommands();
        if (cmds.isEmpty()) {
            context.drawText(this.textRenderer, "§8(empty — add commands above)", this.width / 2 - 140, y, 0x888888, false);
        } else {
            for (int i = 0; i < cmds.size(); i++) {
                int rowY = y + i * 16;
                if (rowY > this.height - 50) break;
                boolean hovered = mouseX >= this.width / 2 - 140 && mouseX <= this.width / 2 + 140
                        && mouseY >= rowY && mouseY <= rowY + 14;
                int color = hovered ? 0xFFFF5555 : 0xFFCCCCCC;
                context.drawText(this.textRenderer, (i + 1) + ". " + cmds.get(i), this.width / 2 - 140, rowY, color, false);
            }
        }

        context.drawText(this.textRenderer, "§7Interval: every §f" + module.getDelaySeconds() + "§7 sec | Status: "
                + (module.isEnabled() ? "§aON" : "§cOFF"), this.width / 2 - 140, this.height - 50, 0xAAAAAA, false);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            var cmds = module.getCommands();
            int y = 100;
            for (int i = 0; i < cmds.size(); i++) {
                int rowY = y + i * 16;
                if (mouseX >= this.width / 2 - 140 && mouseX <= this.width / 2 + 140
                        && mouseY >= rowY && mouseY <= rowY + 14) {
                    module.removeCommand(i);
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
