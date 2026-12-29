package ru.dreamvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;
import ru.dreamvisuals.gui.ClickGuiScreen;
import ru.dreamvisuals.module.ModuleManager;
import ru.dreamvisuals.module.modules.*;

public class DreamVisualsClient implements ClientModInitializer {

    public static final String MOD_ID = "dream-visuals";
    public static ModuleManager moduleManager;
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();

        moduleManager.register(new FullbrightModule());
        moduleManager.register(new JumpCirclesModule());
        moduleManager.register(new TrailsModule());
        moduleManager.register(new HitParticlesModule());
        moduleManager.register(new TargetHudModule());
        moduleManager.register(new KeystrokesModule());
        moduleManager.register(new CustomCrosshairModule());
        moduleManager.register(new InfoHudModule());
        moduleManager.register(new AutoCommandModule());
        moduleManager.register(new AutoEatModule());
        moduleManager.register(new AutoSprintModule());

        // Info HUD on by default
        if (moduleManager.getModule("Info HUD") != null) {
            moduleManager.getModule("Info HUD").setEnabled(true);
        }

        // Insert key
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.dream-visuals.opengui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_INSERT,
                "category.dream-visuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                } else if (client.currentScreen instanceof ClickGuiScreen) {
                    client.setScreen(null);
                }
            }
            moduleManager.onTick();
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            moduleManager.onHudRender(drawContext, tickCounter.getTickDelta(false));
        });

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClient) {
                var module = moduleManager.getModule("Hit Particles");
                if (module instanceof HitParticlesModule hitParticles && hitParticles.isEnabled()) {
                    hitParticles.onAttack(entity);
                }
            }
            return ActionResult.PASS;
        });

        System.out.println("[DreamVisuals] Loaded successfully!");
    }
}
