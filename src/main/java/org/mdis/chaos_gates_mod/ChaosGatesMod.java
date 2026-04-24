package org.mdis.chaos_gates_mod;

import net.fabricmc.api.ModInitializer;

public class ChaosGatesMod implements ModInitializer {
    public static final String MOD_ID = "chaos_gates_mod";

    @Override
    public void onInitialize() {
        ChaosEffects.register();
        ChaosEntities.register();
        ChaosWorldEvents.register();
    }
}
