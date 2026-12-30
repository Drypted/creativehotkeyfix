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
    // (method = "keyPressed" without a descriptor works for both the old keyPressed(int, int, int)
    // signature (1.20.x - 1.21.8) and the newer keyPressed(KeyEvent) signature (26.4+))
    @ModifyVariable(method = "keyPressed", at = @At(value = "STORE"), ordinal = 1)
    private boolean expandPressingNumber(boolean original)
    {
        // ignore the number key check entirely
        return true; // since only used in an && condition
    }
}
