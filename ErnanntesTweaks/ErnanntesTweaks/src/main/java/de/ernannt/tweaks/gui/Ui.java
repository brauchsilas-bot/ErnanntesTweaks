package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.DrawContext;

final class Ui {
    static int panel(boolean hover) {
        int alpha = (int) (Math.min(1f, Config.get().opacity + (hover ? 0.2f : 0f)) * 255);
        return (alpha << 24) | 0x0C0C12;
    }

    static int accent() {
        return 0xFF000000 | Config.get().accent;
    }

    /** Rechteck mit leicht runden Ecken und optionalem Rand. */
    static void box(DrawContext c, int x, int y, int w, int h, boolean hover, boolean active) {
        int bg = panel(hover);
        c.fill(x + 1, y, x + w - 1, y + h, bg);
        c.fill(x, y + 1, x + 1, y + h - 1, bg);
        c.fill(x + w - 1, y + 1, x + w, y + h - 1, bg);
        if (Config.get().borders && (hover || active)) {
            int a = accent();
            c.fill(x + 1, y, x + w - 1, y + 1, a);
            c.fill(x + 1, y + h - 1, x + w - 1, y + h, a);
            c.fill(x, y + 1, x + 1, y + h - 1, a);
            c.fill(x + w - 1, y + 1, x + w, y + h - 1, a);
        } else if (active) {
            c.fill(x + 4, y + h - 2, x + w - 4, y + h - 1, accent());
        }
    }
}
