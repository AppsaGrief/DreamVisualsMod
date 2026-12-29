package ru.dreamvisuals.module.modules;

import ru.dreamvisuals.module.Module;

import java.util.ArrayList;
import java.util.List;

public class AutoCommandModule extends Module {
    private final List<String> commands = new ArrayList<>();
    private int delaySeconds = 5;
    private int tickCounter = 0;
    private int commandIndex = 0;

    public AutoCommandModule() {
        super("AutoCommand", "Автоматически отправляет команды по таймеру");
        // default examples (empty by default is safer)
    }

    public List<String> getCommands() {
        return commands;
    }

    public void addCommand(String cmd) {
        if (cmd == null || cmd.isBlank()) return;
        String c = cmd.trim();
        if (!c.startsWith("/")) c = "/" + c;
        commands.add(c);
    }

    public void removeCommand(int index) {
        if (index >= 0 && index < commands.size()) {
            commands.remove(index);
            if (commandIndex >= commands.size()) commandIndex = 0;
        }
    }

    public int getDelaySeconds() {
        return delaySeconds;
    }

    public void setDelaySeconds(int seconds) {
        this.delaySeconds = Math.max(1, Math.min(3600, seconds));
    }

    @Override
    public void onEnable() {
        tickCounter = 0;
        commandIndex = 0;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.getNetworkHandler() == null) return;
        if (commands.isEmpty()) return;

        tickCounter++;
        int delayTicks = delaySeconds * 20;
        if (tickCounter < delayTicks) return;

        tickCounter = 0;
        String cmd = commands.get(commandIndex % commands.size());
        commandIndex = (commandIndex + 1) % commands.size();

        // Send as chat command
        mc.getNetworkHandler().sendChatCommand(cmd.startsWith("/") ? cmd.substring(1) : cmd);
    }
}
