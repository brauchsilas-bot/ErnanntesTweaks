package de.ernannt.tweaks.mixin;

import de.ernannt.tweaks.Config;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(InGameOverlayRenderer.class)
public class FireMixin {
    @ModifyArg(method = "renderFireOverlay", index = 1, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"))
    private static float ernannt$lowFire(float y) {
        Config cfg = Config.get();
        return cfg.enabled && cfg.lowFire ? y - cfg.fireOffset : y;
    }
}
