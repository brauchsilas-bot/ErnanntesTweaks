package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.screen.Screen;

class GeneralScreen extends BaseScreen {
    GeneralScreen(Screen parent) {
        super("Allgemein", parent);
    }

    @Override
    protected void init() {
        Config cfg = Config.get();
        int w = 220, x = (width - w) / 2, y = 32;
        addDrawableChild(new Slider(x, y, w, "Alle Items in der Hand", 0.1f, 2f, cfg.heldScale, v -> cfg.heldScale = v));
        addDrawableChild(new Slider(x, y + 24, w, "Gedroppte Items", 0.25f, 3f, cfg.droppedScale, v -> cfg.droppedScale = v));
        addDrawableChild(new Slider(x, y + 48, w, "Totem-Pop", 0.1f, 1.5f, cfg.totemPopScale, v -> cfg.totemPopScale = v));
        addDrawableChild(new Slider(x, y + 72, w, "Low Fire Tiefe", 0f, 0.6f, cfg.fireOffset, v -> cfg.fireOffset = v));
        button(x, y + 100, w, "Zurück", this::close);
    }
}
