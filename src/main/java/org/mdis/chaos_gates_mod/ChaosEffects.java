package org.mdis.chaos_gates_mod;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ChaosEffects {
    // Цвет взят у Bad Omen (3484199 в десятичной системе, что соответствует 0x352D27)
    public static final StatusEffect HERETIC = new HereticStatusEffect();

    private static class HereticStatusEffect extends StatusEffect {
        protected HereticStatusEffect() {
            super(StatusEffectCategory.HARMFUL, 3484199);
        }
    }

    public static void register() {
        Registry.register(Registries.STATUS_EFFECT, new Identifier(ChaosGatesMod.MOD_ID, "heretic"), HERETIC);
    }
}
