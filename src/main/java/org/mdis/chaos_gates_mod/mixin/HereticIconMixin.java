package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.client.texture.StatusEffectSpriteManager;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.util.Identifier;
import org.mdis.chaos_gates_mod.ChaosEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(StatusEffectSpriteManager.class)
public class HereticIconMixin {
    @ModifyVariable(method = "getSprite", at = @At("HEAD"), argsOnly = true)
    private StatusEffect chaosGates$useBadOmenIcon(StatusEffect effect) {
        if (effect == ChaosEffects.HERETIC) {
            return net.minecraft.entity.effect.StatusEffects.BAD_OMEN;
        }
        return effect;
    }
}
