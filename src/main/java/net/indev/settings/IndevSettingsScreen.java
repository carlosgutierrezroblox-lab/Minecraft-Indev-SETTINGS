package net.indev.settings;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class IndevSettingsScreen extends Screen {
    private final Screen parent;
    private int rowY;
    public IndevSettingsScreen(Screen parent) { super(Component.literal("Minecraft Indev Settings")); this.parent = parent; }

    @Override protected void init() {
        int w = 250, x = (width - w) / 2;
        rowY = Math.max(42, height / 2 - 105);
        addToggle(x, w, "Ocultar barra de comida", () -> IndevConfig.hideFoodBar, v -> IndevConfig.hideFoodBar = v);
        addToggle(x, w, "Ocultar barra de experiencia", () -> IndevConfig.hideExperienceBar, v -> IndevConfig.hideExperienceBar = v);
        addToggle(x, w, "Ocultar indicador de correr", () -> IndevConfig.hideSprintIndicator, v -> IndevConfig.hideSprintIndicator = v);
        addToggle(x, w, "Texto Minecraft Indev 26.3", () -> IndevConfig.showIndevLabel, v -> IndevConfig.showIndevLabel = v);
        addToggle(x, w, "Neblina clásica Indev", () -> IndevConfig.classicFog, v -> IndevConfig.classicFog = v);
        addToggle(x, w, "Agua estilo Indev", () -> IndevConfig.oldWater, v -> IndevConfig.oldWater = v);
        addToggle(x, w, "Lava estilo Indev", () -> IndevConfig.oldLava, v -> IndevConfig.oldLava = v);
        addRenderableWidget(Button.builder(Component.literal("Abrir inventario Indev"), b -> this.minecraft.gui.setScreen(new IndevInventoryPreviewScreen(this))).bounds(x, rowY + 5, w, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Volver"), b -> this.minecraft.gui.setScreen(parent)).bounds(x, height - 28, w, 20).build());
    }
    private void addToggle(int x, int w, String label, java.util.function.BooleanSupplier getter, java.util.function.Consumer<Boolean> setter) {
        boolean current = getter.getAsBoolean();
        addRenderableWidget(Button.builder(toggleText(label, current), button -> { boolean next = !getter.getAsBoolean(); setter.accept(next); button.setMessage(toggleText(label, next)); }).bounds(x, rowY, w, 20).build());
        rowY += 23;
    }
    private Component toggleText(String label, boolean enabled) { return Component.literal(label + ": " + (enabled ? "ON" : "OFF")); }
    @Override public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        extractBackground(g, mouseX, mouseY, partialTick);
        g.centeredText(font, "MINECRAFT INDEV SETTINGS", width / 2, 18, 0xFFFFFFFF);
        super.extractRenderState(g, mouseX, mouseY, partialTick);
    }
    @Override public void onClose() { minecraft.gui.setScreen(parent); }
}
