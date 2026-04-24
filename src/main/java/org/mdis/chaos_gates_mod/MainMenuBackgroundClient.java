package org.mdis.chaos_gates_mod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.util.Identifier;
import org.mdis.chaos_gates_mod.client.renderer.ChaosPillagerBossRenderer;
import org.mdis.chaos_gates_mod.client.renderer.ChaosPillagerRenderer;

public class MainMenuBackgroundClient implements ClientModInitializer {
    public static final Identifier MENU_BG =
            new Identifier("chaos_gates_mod", "textures/gui/bg_mmod.png");

    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ChaosEntities.CHAOS_PILLAGER, ChaosPillagerRenderer::new);
        EntityRendererRegistry.register(ChaosEntities.CHAOS_PILLAGER_BOSS, ChaosPillagerBossRenderer::new);
    }
}
