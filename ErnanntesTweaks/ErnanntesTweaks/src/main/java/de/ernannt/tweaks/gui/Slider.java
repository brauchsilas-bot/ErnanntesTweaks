package de.ernannt.tweaks.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.Locale;
import java.util.function.Consumer;

class Slider extends SliderWidget {
    private final String name;
    private final float min, max;
    private final Consumer<Float> setter;

    Slider(int x, int y, int w, String name, float min, float max, float start, Consumer<Float> setter) {
        super(x, y, w, 20, Text.empty(), Math.clamp((start - min) / (max - min), 0f, 1f));
        this.name = name;
        this.min = min;
        this.max = max;
        this.setter = setter;
        updateMessage();
    }

    private float current() {
        return min + (float) value * (max - min);
    }

    @Override
    protected void updateMessage() {
        // wird auch vom Superkonstruktor-Pfad genutzt, daher null-sicher
        if (name != null) setMessage(Text.literal(name + ": " + String.format(Locale.ROOT, "%.2f", current())));
    }

    @Override
    protected void applyValue() {
        setter.accept(current());
    }

    @Override
    public void renderWidget(DrawContext c, int mouseX, int mouseY, float delta) {
        Ui.box(c, getX(), getY(), width, height, isHovered(), false);
        int knob = getX() + 2 + (int) (value * (width - 4));
        c.fill(getX() + 2, getY() + height - 3, knob, getY() + height - 1, Ui.accent());
        c.drawCenteredTextWithShadow(MinecraftClient.getInstance().textRenderer,
                getMessage(), getX() + width / 2, getY() + 6, 0xFFFFFFFF);
    }
}
