package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.screen.Screen;

class DesignScreen extends BaseScreen {
    private static final String[] NAMES = {"Lila", "Blau", "Grün", "Rot", "Gold", "Pink"};
    private static final int[] COLORS = {0x8B5CF6, 0x3B82F6, 0x22C55E, 0xEF4444, 0xF5B301, 0xEC4899};

    DesignScreen(Screen parent) {
        super("Design", parent);
    }

    private void channel(int shift, float v) {
        Config cfg = Config.get();
        cfg.accent = (cfg.accent & ~(0xFF << shift)) | (Math.round(v) << shift);
    }

    @Override
    protected void init() {
        Config cfg = Config.get();
        int w = 220, x = (width - w) / 2, y = 30;

        for (int i = 0; i < COLORS.length; i++) {
            int color = COLORS[i];
            String name = NAMES[i];
            addDrawableChild(new Card(x + (i % 3) * 74, y + (i / 3) * 22, 72, 20, null,
                    () -> name,
                    () -> cfg.accent == color,
                    () -> { cfg.accent = color; clearAndInit(); }));
        }
        addDrawableChild(new Slider(x, y + 46, 72, "R", 0, 255, cfg.accent >> 16 & 255, v -> channel(16, v)));
        addDrawableChild(new Slider(x + 74, y + 46, 72, "G", 0, 255, cfg.accent >> 8 & 255, v -> channel(8, v)));
        addDrawableChild(new Slider(x + 148, y + 46, 72, "B", 0, 255, cfg.accent & 255, v -> channel(0, v)));
        addDrawableChild(new Slider(x, y + 70, w, "Deckkraft", 0.2f, 1f, cfg.opacity, v -> cfg.opacity = v));
        addDrawableChild(new Card(x, y + 94, w, 20, null,
                () -> "Ränder: " + (cfg.borders ? "AN" : "AUS"), () -> cfg.borders,
                () -> cfg.borders = !cfg.borders));
        button(x, y + 118, w, "Zurück", this::close);
    }
}
