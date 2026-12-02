package net.indev.settings;

import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class HideFoodBarMixin {
    @Inject(method = "extractFood", at = @At("HEAD"), cancellable = true)
    private static void minecraftIndevSettings$hideFoodBar(CallbackInfo ci) {
        if (IndevConfig.hideFoodBar) ci.cancel();
    }
}
