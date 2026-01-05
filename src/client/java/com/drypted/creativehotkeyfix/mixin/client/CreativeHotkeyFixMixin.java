package com.drypted.creativehotkeyfix.mixin.client;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeHotkeyFixMixin
{
    // updating a boolean that originally checked if the pressed key was a number key
    // a boolean that is initialized second
    @ModifyVariable(method = "keyPressed(III)Z", at = @At(value = "STORE"), ordinal = 1)
    private boolean expandPressingNumber(boolean original, int i, int j, int k)
    {
        // ignore the number key check entirely
        return true; // since only used in an && condition
    }
}
