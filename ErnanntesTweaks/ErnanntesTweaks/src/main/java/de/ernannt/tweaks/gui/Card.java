package de.ernannt.tweaks.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/** Flacher Button, optional mit Item-Icon (Kachel). */
class Card extends PressableWidget {
    private final ItemStack icon;
    private final Supplier<String> label;
    private final BooleanSupplier active_;
    private final Runnable action;

    Card(int x, int y, int w, int h, ItemStack icon, Supplier<String> label, BooleanSupplier on, Runnable action) {
        super(x, y, w, h, Text.literal(label.get()));
        this.icon = icon;
        this.label = label;
        this.active_ = on;
        this.action = action;
    }

    @Override
    public void onPress() {
        action.run();
    }

    @Override
    protected void renderWidget(DrawContext c, int mouseX, int mouseY, float delta) {
        Ui.box(c, getX(), getY(), width, height, isHovered(), active_.getAsBoolean());
        var font = MinecraftClient.getInstance().textRenderer;
        int cx = getX() + width / 2;
        int color = active_.getAsBoolean() ? 0xFFFFFFFF : 0xFFC4C4CC;
        if (icon != null) {
            c.drawItem(icon, cx - 8, getY() + 6);
            c.drawCenteredTextWithShadow(font, label.get(), cx, getY() + height - 14, color);
        } else {
            c.drawCenteredTextWithShadow(font, label.get(), cx, getY() + (height - 8) / 2, color);
        }
    }

    @Override
    protected void appendClickableNarrations(NarrationMessageBuilder builder) {
        appendDefaultNarrations(builder);
    }
}
