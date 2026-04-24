package org.mdis.chaos_gates_mod.client.renderer;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import org.mdis.chaos_gates_mod.entity.ChaosPillagerBossEntity;

public class ChaosPillagerBossRenderer extends ChaosPillagerRenderer {
    private static final float BOSS_SCALE = 1.6F;

    public ChaosPillagerBossRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    protected void scale(net.minecraft.entity.mob.PillagerEntity entity, MatrixStack matrices, float amount) {
        matrices.scale(BOSS_SCALE, BOSS_SCALE, BOSS_SCALE);
        super.scale(entity, matrices, amount);
    }
}
