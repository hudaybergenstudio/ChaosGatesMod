package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
    @Inject(
            method = "scale(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/util/math/MatrixStack;F)V",
            at = @At("HEAD")
    )
    private void chaosGates$scalePlayerModel(
            AbstractClientPlayerEntity player,
            MatrixStack matrices,
            float tickDelta,
            CallbackInfo ci
    ) {
        matrices.scale(1.0F, 1.5F, 1.0F);
    }
}
