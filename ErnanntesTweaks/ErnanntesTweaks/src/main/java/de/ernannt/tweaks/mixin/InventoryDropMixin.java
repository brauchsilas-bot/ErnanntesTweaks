package de.ernannt.tweaks.mixin;

import de.ernannt.tweaks.Config;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class InventoryDropMixin {
    @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true)
    private void ernannt$noDrop(int syncId, int slotId, int button, SlotActionType type,
                                PlayerEntity player, CallbackInfo ci) {
        Config cfg = Config.get();
        if (!cfg.enabled || !cfg.dropProtection) return;
        boolean outside = slotId == -999 && type == SlotActionType.PICKUP;
        if (type == SlotActionType.THROW || outside) ci.cancel();
    }
}
