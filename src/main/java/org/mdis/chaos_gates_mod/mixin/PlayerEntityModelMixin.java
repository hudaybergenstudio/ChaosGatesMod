package org.mdis.chaos_gates_mod.mixin;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntityModel.class)
public abstract class PlayerEntityModelMixin {
    @Inject(
            method = "getTexturedModelData(Lnet/minecraft/client/model/Dilation;Z)Lnet/minecraft/client/model/ModelData;",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void chaosGates$buildAstartesModel(
            Dilation dilation,
            boolean slim,
            CallbackInfoReturnable<ModelData> cir
    ) {
        ModelData modelData = BipedEntityModel.getModelData(dilation, 0.0F);
        ModelPartData root = modelData.getRoot();

        root.addChild(
                "head",
                ModelPartBuilder.create().uv(0, 0)
                        .cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, dilation),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        root.addChild(
                "hat",
                ModelPartBuilder.create().uv(32, 0)
                        .cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, dilation.add(0.5F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        root.addChild(
                "body",
                ModelPartBuilder.create().uv(16, 16)
                        .cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, dilation.add(0.35F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );
        root.addChild(
                "jacket",
                ModelPartBuilder.create().uv(16, 32)
                        .cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, dilation.add(0.6F)),
                ModelTransform.pivot(0.0F, 0.0F, 0.0F)
        );

        if (slim) {
            root.addChild(
                    "left_arm",
                    ModelPartBuilder.create().uv(32, 48)
                            .mirrored()
                            .cuboid(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, dilation.add(0.35F))
                            .mirrored(false),
                    ModelTransform.pivot(5.5F, 2.0F, 0.0F)
            );
            root.addChild(
                    "left_sleeve",
                    ModelPartBuilder.create().uv(48, 48)
                            .mirrored()
                            .cuboid(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, dilation.add(0.6F))
                            .mirrored(false),
                    ModelTransform.pivot(5.5F, 2.0F, 0.0F)
            );
            root.addChild(
                    "right_arm",
                    ModelPartBuilder.create().uv(40, 16)
                            .cuboid(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, dilation.add(0.35F)),
                    ModelTransform.pivot(-5.5F, 2.0F, 0.0F)
            );
            root.addChild(
                    "right_sleeve",
                    ModelPartBuilder.create().uv(40, 32)
                            .cuboid(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, dilation.add(0.6F)),
                    ModelTransform.pivot(-5.5F, 2.0F, 0.0F)
            );
        } else {
            root.addChild(
                    "left_arm",
                    ModelPartBuilder.create().uv(32, 48)
                            .mirrored()
                            .cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.35F))
                            .mirrored(false),
                    ModelTransform.pivot(5.5F, 2.0F, 0.0F)
            );
            root.addChild(
                    "left_sleeve",
                    ModelPartBuilder.create().uv(48, 48)
                            .mirrored()
                            .cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.6F))
                            .mirrored(false),
                    ModelTransform.pivot(5.5F, 2.0F, 0.0F)
            );
            root.addChild(
                    "right_arm",
                    ModelPartBuilder.create().uv(40, 16)
                            .cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.35F)),
                    ModelTransform.pivot(-5.5F, 2.0F, 0.0F)
            );
            root.addChild(
                    "right_sleeve",
                    ModelPartBuilder.create().uv(40, 32)
                            .cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.6F)),
                    ModelTransform.pivot(-5.5F, 2.0F, 0.0F)
            );
        }

        root.addChild(
                "left_leg",
                ModelPartBuilder.create().uv(16, 48)
                        .mirrored()
                        .cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.2F))
                        .mirrored(false),
                ModelTransform.pivot(1.9F, 12.0F, 0.0F)
        );
        root.addChild(
                "left_pants",
                ModelPartBuilder.create().uv(0, 48)
                        .mirrored()
                        .cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.45F))
                        .mirrored(false),
                ModelTransform.pivot(1.9F, 12.0F, 0.0F)
        );
        root.addChild(
                "right_leg",
                ModelPartBuilder.create().uv(0, 16)
                        .cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.2F)),
                ModelTransform.pivot(-1.9F, 12.0F, 0.0F)
        );
        root.addChild(
                "right_pants",
                ModelPartBuilder.create().uv(0, 32)
                        .cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, dilation.add(0.45F)),
                ModelTransform.pivot(-1.9F, 12.0F, 0.0F)
        );

        root.addChild(
                "ear",
                ModelPartBuilder.create().uv(24, 0)
                        .cuboid(-3.0F, -6.0F, -1.0F, 6.0F, 6.0F, 1.0F, dilation),
                ModelTransform.NONE
        );
        root.addChild(
                "cloak",
                ModelPartBuilder.create().uv(0, 0)
                        .cuboid(-5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, dilation),
                ModelTransform.pivot(0.0F, 0.0F, 2.5F)
        );

        cir.setReturnValue(modelData);
    }
}
