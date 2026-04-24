package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentTarget;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {
    private static final int CHAOS_GATES_WEAPON_MAX_LEVEL = 7;

    @Shadow
    @Final
    public EnchantmentTarget target;

    @Inject(method = "getMaxLevel", at = @At("RETURN"), cancellable = true)
    private void chaosGates$raiseWeaponEnchantCap(CallbackInfoReturnable<Integer> cir) {
        if (this.target == EnchantmentTarget.WEAPON && cir.getReturnValue() < CHAOS_GATES_WEAPON_MAX_LEVEL) {
            cir.setReturnValue(CHAOS_GATES_WEAPON_MAX_LEVEL);
        }
    }
}
