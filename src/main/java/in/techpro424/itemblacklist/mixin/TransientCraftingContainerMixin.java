package in.techpro424.itemblacklist.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import in.techpro424.itemblacklist.config.Config;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;

@Mixin(TransientCraftingContainer.class)
public abstract class TransientCraftingContainerMixin {
    /*inject into setItem method
      prevents you from using blacklisted items in the crafting table

      whenever you place a blacklisted item into the crafting grid, it gets deleted

      without this mixin, if a blacklisted item is placed into the crafting grid, it remains, and does not get
      deleted*/
    @Inject(at = @At("HEAD"), method = "setItem(ILnet/minecraft/world/item/ItemStack;)V", cancellable = true)
    private void dontSetStack(int slot, ItemStack itemStack, CallbackInfo ci) {

        if(Config.configIncludesItem(itemStack)) ci.cancel();
    }
}
