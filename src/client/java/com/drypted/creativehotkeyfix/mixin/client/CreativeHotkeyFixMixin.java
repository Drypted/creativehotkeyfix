package com.drypted.creativehotkeyfix.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeHotkeyFixMixin extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu>
{
    @Shadow
    private boolean ignoreTextInput;

    public CreativeHotkeyFixMixin(CreativeModeInventoryScreen.ItemPickerMenu abstractContainerMenu, Inventory inventory, Component component)
    {
        super(abstractContainerMenu, inventory, component);
    }

    @Shadow
    protected abstract boolean isCreativeSlot(Slot slot);

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void creativeHotkeyFix(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir)
    {
        // Only apply to creative inventory slots, not player inventory/hotbar
        if (this.hoveredSlot == null || this.hoveredSlot.hasItem() || !this.isCreativeSlot(this.hoveredSlot))
        {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null)
        {
            return;
        }


        // Hotbar keys (1–9)
        for (int i = 0; i < 9; i++)
        {
            if (minecraft.options.keyHotbarSlots[i].matches(keyCode, scanCode))
            {
                ItemStack stack = this.hoveredSlot.getItem().copy();
                stack.setCount(stack.getMaxStackSize());

                player.getInventory().setItem(i, stack);
                player.getInventory().setChanged();

                // Prevent typing into search box
                this.ignoreTextInput = true;

                cir.setReturnValue(true);
                return;
            }
        }

        // Offhand key
        if (minecraft.options.keySwapOffhand.matches(keyCode, scanCode))
        {
            ItemStack stack = this.hoveredSlot.getItem().copy();
            stack.setCount(stack.getMaxStackSize());

            minecraft.player.getInventory().offhand.set(0, stack);
            minecraft.player.getInventory().setChanged();

            this.ignoreTextInput = true;

            cir.setReturnValue(true);
        }
    }
}
