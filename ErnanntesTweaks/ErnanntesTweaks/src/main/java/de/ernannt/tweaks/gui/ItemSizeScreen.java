package de.ernannt.tweaks.gui;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

class ItemSizeScreen extends BaseScreen {
    private String itemId = "";
    private float scale = 1f;
    private String status = "";

    ItemSizeScreen(Screen parent) {
        super("Item-Größe", parent);
    }

    @Override
    protected void init() {
        Config cfg = Config.get();
        int w = 220, x = (width - w) / 2, y = 32;

        TextFieldWidget field = new TextFieldWidget(textRenderer, x, y, w, 20, Text.literal("Item"));
        field.setMaxLength(128);
        field.setText(itemId);
        field.setPlaceholder(Text.literal("z.B. diamond_sword"));
        field.setChangedListener(t -> itemId = t);
        addDrawableChild(field);

        button(x, y + 24, w, "Item aus meiner Hand nehmen", () -> {
            if (client.player == null || client.player.getMainHandStack().isEmpty()) {
                status = "Halte zuerst ein Item in der Hand";
                return;
            }
            itemId = Config.id(client.player.getMainHandStack());
            scale = cfg.itemScales.getOrDefault(itemId, 1f);
            clearAndInit();
        });
        addDrawableChild(new Slider(x, y + 48, w, "Größe", 0.1f, 2.5f, scale, v -> scale = v));

        button(x, y + 72, 108, "Speichern", () -> {
            Identifier id = Identifier.tryParse(itemId.trim());
            if (id == null || !Registries.ITEM.containsId(id)) {
                status = "Dieses Item gibt es nicht";
                return;
            }
            cfg.itemScales.put(id.toString(), scale);
            Config.save();
            status = "Gespeichert: " + id.getPath();
        });
        button(x + 112, y + 72, 108, "Zurücksetzen", () -> {
            Identifier id = Identifier.tryParse(itemId.trim());
            boolean removed = id != null && cfg.itemScales.remove(id.toString()) != null;
            status = removed ? "Zurückgesetzt" : "Für dieses Item war nichts gespeichert";
        });
        button(x, y + 100, w, "Zurück", this::close);
    }

    @Override
    public void render(DrawContext c, int mouseX, int mouseY, float delta) {
        super.render(c, mouseX, mouseY, delta);
        c.drawCenteredTextWithShadow(textRenderer, status, width / 2, 158, 0xFFFFFFFF);
    }
}
