package net.indev.settings;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OptionsScreen.class)
public abstract class OptionsScreenMixin extends Screen {
    protected OptionsScreenMixin() { super(Component.empty()); }

    @Inject(method = "init", at = @At("TAIL"))
    private void minecraftIndevSettings$addButton(CallbackInfo ci) {
        int w = 190;
        int x = (this.width - w) / 2;
        int y = Math.max(8, this.height - 30);
        this.addRenderableWidget(Button.builder(Component.literal("Minecraft Indev Settings"), button ->
            Minecraft.getInstance().gui.setScreen(new IndevSettingsScreen((Screen)(Object)this))
        ).bounds(x, y, w, 20).build());
    }
}
