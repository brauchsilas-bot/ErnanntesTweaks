package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

class CustomItemScreen extends BaseScreen {
    private String source = "";
    private String target = "";
    private String status = "";

    CustomItemScreen(Screen parent) {
        super("Custom Items", parent);
    }

    private TextFieldWidget field(int x, int y, String hint, String text) {
        TextFieldWidget f = new TextFieldWidget(textRenderer, x, y, 220, 20, Text.literal(hint));
        f.setMaxLength(128);
        f.setText(text);
        f.setPlaceholder(Text.literal(hint));
        return addDrawableChild(f);
    }

    @Override
    protected void init() {
        Config cfg = Config.get();
        int x = (width - 220) / 2, y = 32;

        field(x, y, "Dieses Item (z.B. wooden_sword)", source).setChangedListener(t -> source = t);
        field(x, y + 24, "Sieht aus wie (z.B. netherite_sword)", target).setChangedListener(t -> target = t);

        button(x, y + 48, 220, "Item aus meiner Hand nehmen", () -> {
            if (client.player == null || client.player.getMainHandStack().isEmpty()) return;
            source = Config.id(client.player.getMainHandStack());
            target = cfg.itemModels.getOrDefault(source, "");
            clearAndInit();
        });
        button(x, y + 72, 108, "Anwenden", () -> {
            Identifier from = Identifier.tryParse(source.trim());
            Identifier to = Identifier.tryParse(target.trim());
            if (from == null || !Registries.ITEM.containsId(from) || to == null || target.isBlank()) {
                status = "Prüfe die beiden Item-Namen";
                return;
            }
            // to darf auch ein Modell aus einem Resource Pack sein (name:modell)
            cfg.itemModels.put(from.toString(), to.toString());
            Config.save();
            status = "Angewendet";
        });
        button(x + 112, y + 72, 108, "Entfernen", () -> {
            Identifier from = Identifier.tryParse(source.trim());
            boolean removed = from != null && cfg.itemModels.remove(from.toString()) != null;
            status = removed ? "Entfernt" : "Für dieses Item war nichts gespeichert";
        });
        button(x, y + 100, 220, "Zurück", this::close);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        c.drawCenteredTextWithShadow(textRenderer, status, width / 2, 158, 0xFFFFFFFF);
    }
}
