package de.ernannt.tweaks.mixin;

import de.ernannt.tweaks.Config;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(GameRenderer.class)
public class TotemPopMixin {
    @ModifyArgs(method = "renderFloatingItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;scale(FFF)V"))
    private void ernannt$scale(Args args) {
        Config cfg = Config.get();
        if (!cfg.enabled) return;
        float s = cfg.totemPopScale * (cfg.smallTotem ? 0.5f : 1f);
        for (int i = 0; i < 3; i++) args.set(i, (float) args.get(i) * s);
    }
}
