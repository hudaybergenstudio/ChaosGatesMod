package org.mdis.chaos_gates_mod.client.renderer;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.PillagerEntityRenderer;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.util.Identifier;
import org.mdis.chaos_gates_mod.ChaosGatesMod;

public class ChaosPillagerRenderer extends PillagerEntityRenderer {
    private static final Identifier TEXTURE = new Identifier(
            ChaosGatesMod.MOD_ID,
            "textures/entity/illager/chaos_pillager.png"
    );

    public ChaosPillagerRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(PillagerEntity entity) {
        return TEXTURE;
    }
}
