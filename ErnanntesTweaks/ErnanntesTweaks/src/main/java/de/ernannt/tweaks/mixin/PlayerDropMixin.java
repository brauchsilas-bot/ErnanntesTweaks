package de.ernannt.tweaks.mixin;

import de.ernannt.tweaks.Config;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class PlayerDropMixin {
    @Inject(method = "dropSelectedItem", at = @At("HEAD"), cancellable = true)
    private void ernannt$noDrop(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
        Config cfg = Config.get();
        if (cfg.enabled && cfg.dropProtection) cir.setReturnValue(false);
    }
}
