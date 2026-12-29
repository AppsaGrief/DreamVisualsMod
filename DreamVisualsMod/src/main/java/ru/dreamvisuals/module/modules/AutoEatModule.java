package ru.dreamvisuals.module.modules;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import ru.dreamvisuals.module.Module;

public class AutoEatModule extends Module {
    /** Eat when hunger is at or below this value (max 20) */
    private int hungerThreshold = 14;
    private int previousSlot = -1;
    private boolean eating = false;
    private int cooldown = 0;

    public AutoEatModule() {
        super("AutoEat", "Автоматически ест еду при голоде");
    }

    public int getHungerThreshold() {
        return hungerThreshold;
    }

    public void setHungerThreshold(int value) {
        this.hungerThreshold = Math.max(1, Math.min(20, value));
    }

    @Override
    public void onDisable() {
        stopEating();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (mc.currentScreen != null) {
            stopEating();
            return;
        }

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        int hunger = mc.player.getHungerManager().getFoodLevel();
        boolean needsFood = hunger <= hungerThreshold || (eating && hunger < 20);

        if (!needsFood) {
            stopEating();
            return;
        }

        // Already holding food and using it
        if (eating) {
            ItemStack main = mc.player.getMainHandStack();
            if (isFood(main) && mc.player.isUsingItem()) {
                return; // keep eating
            }
            if (isFood(main) && !mc.player.isUsingItem()) {
                // Start or continue use
                mc.options.useKey.setPressed(true);
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                return;
            }
            // Food finished or lost
            stopEating();
            return;
        }

        // Find food in hotbar
        int foodSlot = findFoodSlot();
        if (foodSlot == -1) return;

        previousSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = foodSlot;
        eating = true;
        mc.options.useKey.setPressed(true);
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
    }

    private void stopEating() {
        if (eating) {
            mc.options.useKey.setPressed(false);
            if (previousSlot >= 0 && previousSlot < 9 && mc.player != null) {
                mc.player.getInventory().selectedSlot = previousSlot;
            }
            previousSlot = -1;
            eating = false;
            cooldown = 5; // small delay before next eat check
        }
    }

    private int findFoodSlot() {
        // Prefer current slot if already food
        ItemStack current = mc.player.getMainHandStack();
        if (isFood(current)) {
            return mc.player.getInventory().selectedSlot;
        }
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (isFood(stack)) return i;
        }
        return -1;
    }

    private boolean isFood(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        return stack.get(DataComponentTypes.FOOD) != null;
    }
}
