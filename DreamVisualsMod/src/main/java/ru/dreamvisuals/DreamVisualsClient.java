package ru.dreamvisuals;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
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

        // Register modules
        moduleManager.register(new FullbrightModule());
        moduleManager.register(new JumpCirclesModule());
        moduleManager.register(new TrailsModule());
        moduleManager.register(new HitParticlesModule());
        moduleManager.register(new TargetHudModule());
        moduleManager.register(new KeystrokesModule());
        moduleManager.register(new CustomCrosshairModule());
        moduleManager.register(new InfoHudModule());

        // Keybinding - Home
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.dream-visuals.opengui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_HOME,
                "category.dream-visuals"
        ));

        // Tick events
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }

            // Update modules
            moduleManager.onTick();
        });

        // HUD render
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            moduleManager.onHudRender(drawContext, tickCounter.getTickDelta(false));
        });

        System.out.println("[DreamVisuals] Loaded successfully!");
    }
}