package net.indev.settings;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** Inventario Indev temprano recreado siguiendo la captura del usuario. */
public final class IndevInventoryPreviewScreen extends Screen {
    private final Screen parent;
    public IndevInventoryPreviewScreen(Screen parent) {
        super(Component.literal("Indev Inventory"));
        this.parent = parent;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        extractBackground(g, mouseX, mouseY, partialTick);
        int left = (width - 344) / 2;
        int top = (height - 330) / 2;

        // Ventana gris, borde oscuro y panel del retrato como en la referencia.
        g.fill(left - 3, top - 3, left + 347, top + 333, 0xFF171717);
        g.fill(left, top, left + 344, top + 330, 0xFFC6C6C6);
        g.fill(left + 3, top + 3, left + 341, top + 327, 0xFFBEBEBE);

        // Cuatro ranuras de armadura y retrato negro.
        for (int i = 0; i < 4; i++) slot(g, left + 9, top + 10 + i * 35);
        g.fill(left + 46, top + 10, left + 152, top + 150, 0xFF080808);
        g.fill(left + 48, top + 12, left + 150, top + 148, 0xFF000000);
        g.text(font, "PLAYER NAME", left + 160, top + 12, 0xFF333333, false);
        g.text(font, "ATK: 100", left + 160, top + 43, 0xFF333333, false);
        g.text(font, "DEF: 100", left + 160, top + 60, 0xFF333333, false);
        g.text(font, "SPD: 100", left + 160, top + 77, 0xFF333333, false);

        // Inventario de 27 espacios y barra inferior de 9.
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++) slot(g, left + 9 + col * 36, top + 164 + row * 35);
        for (int col = 0; col < 9; col++) slot(g, left + 9 + col * 36, top + 269);

        // Muestras de objetos con cantidades, colocadas como en la captura.
        item(g, Items.APPLE, left + 11, top + 166, 99);
        item(g, Items.LAPIS_BLOCK, left + 47, top + 166, 99);
        item(g, Items.DIRT, left + 83, top + 166, 99);
        for (int c = 3; c < 9; c++) item(g, Items.DIRT, left + 9 + c * 36, top + 166, 0);
        for (int c = 0; c < 9; c++) item(g, Items.DIRT, left + 9 + c * 36, top + 201, 0);
        for (int c = 0; c < 9; c++) item(g, Items.DIRT, left + 9 + c * 36, top + 236, 0);
        item(g, Items.IRON_SHOVEL, left + 11, top + 271, 0);
        item(g, Items.IRON_PICKAXE, left + 47, top + 271, 0);
        item(g, Items.IRON_AXE, left + 83, top + 271, 0);
        item(g, Items.FLINT_AND_STEEL, left + 119, top + 271, 0);
        item(g, Items.QUARTZ, left + 155, top + 271, 99);
        item(g, Items.QUARTZ, left + 191, top + 271, 99);
        item(g, Items.TNT, left + 227, top + 271, 99);
        item(g, Items.TNT, left + 263, top + 271, 99);
        item(g, Items.TNT, left + 299, top + 271, 99);

        g.centeredText(font, "ESC - BACK", width / 2, top + 337, 0xFFFFFFFF);
        super.extractRenderState(g, mouseX, mouseY, partialTick);
    }

    private void slot(GuiGraphicsExtractor g, int x, int y) {
        g.fill(x, y, x + 34, y + 33, 0xFF555555);
        g.fill(x + 2, y + 2, x + 32, y + 31, 0xFFB7B7B7);
        g.fill(x + 2, y + 2, x + 32, y + 3, 0xFFE3E3E3);
        g.fill(x + 2, y + 2, x + 3, y + 31, 0xFFE3E3E3);
    }
    private void item(GuiGraphicsExtractor g, net.minecraft.world.item.Item item, int x, int y, int count) {
        ItemStack stack = new ItemStack(item, count > 0 ? count : 1);
        g.fakeItem(stack, x + 7, y + 6);
        if (count > 0) g.itemDecorations(font, stack, x + 7, y + 6);
    }
    @Override public void onClose() { this.minecraft.gui.setScreen(parent); }
}
