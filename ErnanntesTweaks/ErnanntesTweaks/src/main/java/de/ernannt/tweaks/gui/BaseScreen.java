package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

abstract class BaseScreen extends Screen {
    protected final Screen parent;
    private final String heading;

    BaseScreen(String heading, Screen parent) {
        super(Text.literal(heading));
        this.heading = heading;
        this.parent = parent;
    }

    protected Card button(int x, int y, int w, String label, Runnable action) {
        return addDrawableChild(new Card(x, y, w, 20, null, () -> label, () -> false, action));
    }

    protected Card tile(int x, int y, int w, int h, Item icon, String label,
                        java.util.function.BooleanSupplier on, Runnable action) {
        return addDrawableChild(new Card(x, y, w, h, new ItemStack(icon), () -> label, on, action));
    }

    @Override
    public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
        c.fill(0, 0, width, height, 0x66000000);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        c.getMatrices().push();
        c.getMatrices().translate(width / 2f, 8f, 0f);
        c.getMatrices().scale(1.5f, 1.5f, 1f);
        c.drawCenteredTextWithShadow(textRenderer, heading, 0, 0, Ui.accent());
        c.getMatrices().pop();
    }

    @Override
    public void close() {
        Config.save();
        client.setScreen(parent);
    }
}
