package ru.dreamvisuals.mixin;

import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.dreamvisuals.DreamVisualsClient;
import ru.dreamvisuals.module.Module;
import ru.dreamvisuals.module.modules.FullbrightModule;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    // Optional: extra fullbright support via night vision effect simulation if needed
    // For 1.21.11 gamma is usually enough, but this can help on some servers
}