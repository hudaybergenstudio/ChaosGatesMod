package org.mdis.chaos_gates_mod;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.mdis.chaos_gates_mod.entity.ChaosPillagerBossEntity;
import org.mdis.chaos_gates_mod.entity.ChaosPillagerEntity;

public final class ChaosEntities {
    public static final EntityType<ChaosPillagerEntity> CHAOS_PILLAGER = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(ChaosGatesMod.MOD_ID, "chaosits"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ChaosPillagerEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6F, 1.95F))
                    .trackRangeBlocks(8)
                    .build()
    );
    public static final EntityType<ChaosPillagerBossEntity> CHAOS_PILLAGER_BOSS = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(ChaosGatesMod.MOD_ID, "chaos_boss"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, ChaosPillagerBossEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0F, 3.2F))
                    .trackRangeBlocks(10)
                    .build()
    );

    private ChaosEntities() {
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(CHAOS_PILLAGER, PillagerEntity.createPillagerAttributes());
        FabricDefaultAttributeRegistry.register(CHAOS_PILLAGER_BOSS, createChaosBossAttributes());
    }

    private static DefaultAttributeContainer.Builder createChaosBossAttributes() {
        return PillagerEntity.createPillagerAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 80.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 12.0D)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25D)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 40.0D);
    }
}
