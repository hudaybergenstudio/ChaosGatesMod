package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.UUID;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    private static final float CHAOS_GATES_PLAYER_WIDTH = 0.6F;
    private static final float CHAOS_GATES_PLAYER_HEIGHT = 3.0F;
    private static final float CHAOS_GATES_EYE_HEIGHT = 2.74F;
    private static final UUID CHAOS_GATES_HEALTH_MODIFIER_ID = UUID.fromString("1b210f3e-d6a5-48d1-a7dd-4998f6a15201");
    private static final UUID CHAOS_GATES_DAMAGE_MODIFIER_ID = UUID.fromString("5ef6eddf-baa0-4213-95e7-a5c6751c2d92");
    private static final EntityAttributeModifier CHAOS_GATES_HEALTH_MODIFIER = new EntityAttributeModifier(
            CHAOS_GATES_HEALTH_MODIFIER_ID,
            "Chaos Gates Astartes Health",
            1.0D,
            EntityAttributeModifier.Operation.MULTIPLY_TOTAL
    );
    private static final EntityAttributeModifier CHAOS_GATES_DAMAGE_MODIFIER = new EntityAttributeModifier(
            CHAOS_GATES_DAMAGE_MODIFIER_ID,
            "Chaos Gates Astartes Damage",
            0.5D,
            EntityAttributeModifier.Operation.MULTIPLY_TOTAL
    );

    @Inject(method = "getDimensions(Lnet/minecraft/entity/EntityPose;)Lnet/minecraft/entity/EntityDimensions;", at = @At("HEAD"), cancellable = true)
    private void chaosGates$overrideDimensions(EntityPose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        if (pose == EntityPose.STANDING) {
            cir.setReturnValue(EntityDimensions.changing(CHAOS_GATES_PLAYER_WIDTH, CHAOS_GATES_PLAYER_HEIGHT));
        }
    }

    @Inject(method = "getActiveEyeHeight(Lnet/minecraft/entity/EntityPose;Lnet/minecraft/entity/EntityDimensions;)F", at = @At("HEAD"), cancellable = true)
    private void chaosGates$overrideEyeHeight(EntityPose pose, EntityDimensions dimensions, CallbackInfoReturnable<Float> cir) {
        if (pose == EntityPose.STANDING) {
            cir.setReturnValue(CHAOS_GATES_EYE_HEIGHT);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void chaosGates$applyAstartesAttributes(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        chaosGates$applyModifier(player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH), CHAOS_GATES_HEALTH_MODIFIER);
        chaosGates$applyModifier(player.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE), CHAOS_GATES_DAMAGE_MODIFIER);

        if (player.getHealth() > player.getMaxHealth()) {
            player.setHealth(player.getMaxHealth());
        }
    }

    @ModifyArg(
            method = "addExhaustion(F)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/player/HungerManager;addExhaustion(F)V"
            ),
            index = 0
    )
    private float chaosGates$reduceExhaustion(float exhaustion) {
        return exhaustion * 0.5F;
    }

    private static void chaosGates$applyModifier(EntityAttributeInstance attribute, EntityAttributeModifier modifier) {
        if (attribute != null && !attribute.hasModifier(modifier)) {
            attribute.addPersistentModifier(modifier);
        }
    }
}
