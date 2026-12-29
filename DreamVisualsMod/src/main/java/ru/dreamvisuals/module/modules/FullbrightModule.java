package ru.dreamvisuals.module.modules;

import ru.dreamvisuals.module.Module;

public class FullbrightModule extends Module {
    private double previousGamma = 1.0;

    public FullbrightModule() {
        super("Fullbright", "Максимальная яркость (как Full Bright в Pulse)");
    }

    @Override
    public void onEnable() {
        if (mc.options != null) {
            previousGamma = mc.options.getGamma().getValue();
            mc.options.getGamma().setValue(16.0); // max
        }
    }

    @Override
    public void onDisable() {
        if (mc.options != null) {
            mc.options.getGamma().setValue(previousGamma);
        }
    }

    @Override
    public void onTick() {
        // Keep gamma high every tick in case something resets it
        if (mc.options != null && mc.options.getGamma().getValue() < 15.0) {
            mc.options.getGamma().setValue(16.0);
        }
    }
}