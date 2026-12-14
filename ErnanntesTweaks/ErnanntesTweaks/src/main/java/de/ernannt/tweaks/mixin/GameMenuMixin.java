package de.ernannt.tweaks.mixin;

import de.ernannt.tweaks.gui.MainScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuMixin extends Screen {
    private GameMenuMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void ernannt$addIcon(CallbackInfo ci) {
        addDrawableChild(ButtonWidget.builder(Text.literal("§d§lET"),
                        b -> client.setScreen(new MainScreen(this)))
                .dimensions(8, height / 2 - 12, 24, 24)
                .build());
    }
}
