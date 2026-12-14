package de.ernannt.tweaks.mixin;

import de.ernannt.tweaks.Config;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelManager.class)
public class ItemModelMixin {
    /** Tauscht nur fürs Rendern das Modell; das echte Item bleibt unverändert. */
    @ModifyVariable(method = "update", at = @At("HEAD"), argsOnly = true)
    private ItemStack ernannt$swapModel(ItemStack stack) {
        Config cfg = Config.get();
        if (!cfg.enabled || stack.isEmpty() || cfg.itemModels.isEmpty()) return stack;
        String target = cfg.itemModels.get(Config.id(stack));
        Identifier model = target == null ? null : Identifier.tryParse(target);
        if (model == null) return stack;
        ItemStack copy = stack.copy();
        copy.set(DataComponentTypes.ITEM_MODEL, model);
        return copy;
    }
}
