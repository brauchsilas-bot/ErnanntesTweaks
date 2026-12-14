package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Items;

public class MainScreen extends BaseScreen {
    public MainScreen(Screen parent) {
        super("ErnanntesTweaks", parent);
    }

    @Override
    protected void init() {
        Config cfg = Config.get();
        int gap = 6;
        int w = Math.min(88, (width - 5 * gap) / 4);
        int h = 46;
        int x = (width - (4 * w + 3 * gap)) / 2;
        int y = Math.max(28, height / 2 - 66);
        int s = w + gap;

        tile(x, y, w, h, Items.BARRIER, "Drop-Schutz", () -> cfg.dropProtection,
                () -> cfg.dropProtection = !cfg.dropProtection);
        tile(x + s, y, w, h, Items.TOTEM_OF_UNDYING, "Small Totem", () -> cfg.smallTotem,
                () -> cfg.smallTotem = !cfg.smallTotem);
        tile(x + 2 * s, y, w, h, Items.SHIELD, "Small Shield", () -> cfg.smallShield,
                () -> cfg.smallShield = !cfg.smallShield);
        tile(x + 3 * s, y, w, h, Items.CAMPFIRE, "Low Fire", () -> cfg.lowFire,
                () -> cfg.lowFire = !cfg.lowFire);

        int y2 = y + h + gap;
        tile(x, y2, w, h, Items.DIAMOND_SWORD, "Item-Größe", () -> false,
                () -> client.setScreen(new ItemSizeScreen(this)));
        tile(x + s, y2, w, h, Items.SPYGLASS, "Allgemein", () -> false,
                () -> client.setScreen(new GeneralScreen(this)));
        tile(x + 2 * s, y2, w, h, Items.ITEM_FRAME, "Custom Items", () -> false,
                () -> client.setScreen(new CustomItemScreen(this)));
        tile(x + 3 * s, y2, w, h, Items.PAINTING, "Design", () -> false,
                () -> client.setScreen(new DesignScreen(this)));

        int y3 = y2 + h + gap;
        addDrawableChild(new Card(x, y3, 2 * w + gap, 20, null,
                () -> "Mod: " + (cfg.enabled ? "AN" : "AUS"), () -> cfg.enabled,
                () -> cfg.enabled = !cfg.enabled));
        button(x + 2 * s, y3, 2 * w + gap, "Fertig", this::close);
    }
}
