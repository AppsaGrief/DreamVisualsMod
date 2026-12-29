package ru.dreamvisuals.module.modules;

import ru.dreamvisuals.module.Module;

public class AutoSprintModule extends Module {

    public AutoSprintModule() {
        super("AutoSprint", "Автоматический бег при движении вперёд");
    }

    @Override
    public void onTick() {
        if (mc.player == null) return;
        if (mc.currentScreen != null) return;

        // Sprint when moving forward and able to sprint
        if (mc.player.forwardSpeed > 0
                && !mc.player.isSneaking()
                && !mc.player.isUsingItem()
                && mc.player.getHungerManager().getFoodLevel() > 6) {
            mc.player.setSprinting(true);
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null) {
            mc.player.setSprinting(false);
        }
    }
}
