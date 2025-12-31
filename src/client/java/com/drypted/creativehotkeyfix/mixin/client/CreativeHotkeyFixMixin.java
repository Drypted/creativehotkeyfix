package com.drypted.creativehotkeyfix.mixin.client;

import net.minecraft.client.MinecraftClient;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeInventoryScreen.class)
public abstract class CreativeHotkeyFixMixin extends HandledScreen<CreativeInventoryScreen.CreativeScreenHandler> {

    @Shadow private boolean ignoreTypedCharacter;

    @Shadow protected abstract boolean isCreativeInventorySlot(Slot slot);

    private CreativeHotkeyFixMixin() { super(null, null, null); }

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void creativeHotkeyFix(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (focusedSlot == null || !focusedSlot.hasStack()) return;

        // Only apply to creative inventory slots, not player inventory/hotbar
        if (!this.isCreativeInventorySlot(focusedSlot)) return;

        MinecraftClient client = MinecraftClient.getInstance();

        for (int i = 0; i < 9; i++) {
            if (client.options.hotbarKeys[i].matchesKey(keyCode, scanCode)) {
                // Clone the item into the hotbar slot directly
                ItemStack stack = focusedSlot.getStack().copy();
                stack.setCount(stack.getMaxCount());
                client.player.getInventory().setStack(i, stack);
                client.player.getInventory().markDirty();

                // Prevent the character from being typed in the search box
                this.ignoreTypedCharacter = true;

                cir.setReturnValue(true); // consume the key
                return;
            }
        }

        // Handle offhand key
        if (client.options.swapHandsKey.matchesKey(keyCode, scanCode)) {
            ItemStack stack = focusedSlot.getStack().copy();
            stack.setCount(stack.getMaxCount());
            client.player.getInventory().offHand.set(0, stack);
            client.player.getInventory().markDirty();

            this.ignoreTypedCharacter = true;

            cir.setReturnValue(true);
            return;
        }
    }
}
