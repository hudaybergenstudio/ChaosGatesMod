package org.mdis.chaos_gates_mod;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import org.mdis.chaos_gates_mod.entity.ChaosPillagerBossEntity;
import org.mdis.chaos_gates_mod.entity.ChaosPillagerEntity;

import java.util.List;

public final class ChaosWorldEvents {
    private static final int VILLAGE_SCAN_RADIUS = 64;
    private static final int SPAWN_DISTANCE_MIN = 24;
    private static final int SPAWN_DISTANCE_MAX = 40;
    private static final int VILLAGE_SPAWN_INTERVAL = 80;
    private static final float VILLAGE_SPAWN_CHANCE = 0.30F;
    private static final float CHAOS_BOSS_SPAWN_CHANCE = 0.05F;

    private ChaosWorldEvents() {
    }

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof PillagerEntity pillager && !(pillager instanceof ChaosPillagerEntity)) {
                replacePillager(world, pillager);
            }
        });

        ServerTickEvents.END_WORLD_TICK.register(ChaosWorldEvents::spawnChaosNearVillages);

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (entity instanceof VillagerEntity && damageSource.getAttacker() instanceof ServerPlayerEntity player) {
                applyHereticCurse(player);
            }
        });
    }

    private static void applyHereticCurse(ServerPlayerEntity player) {
        player.addStatusEffect(new StatusEffectInstance(ChaosEffects.HERETIC, StatusEffectInstance.INFINITE, 0, false, true, true));
    }

    private static void replacePillager(ServerWorld world, PillagerEntity pillager) {
        if (pillager.isRemoved() || world.isClient()) {
            return;
        }

        ChaosPillagerEntity chaosPillager = ChaosEntities.CHAOS_PILLAGER.create(world);
        if (chaosPillager == null) {
            return;
        }

        chaosPillager.refreshPositionAndAngles(
                pillager.getX(),
                pillager.getY(),
                pillager.getZ(),
                pillager.getYaw(),
                pillager.getPitch()
        );
        chaosPillager.setHealth(pillager.getHealth());
        chaosPillager.setAiDisabled(pillager.isAiDisabled());
        chaosPillager.setLeftHanded(pillager.isLeftHanded());
        chaosPillager.setCustomName(pillager.getCustomName());
        chaosPillager.setCustomNameVisible(pillager.isCustomNameVisible());
        chaosPillager.setPersistent();

        if (pillager.isPatrolLeader()) {
            chaosPillager.setPatrolLeader(true);
        }

        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (slot != EquipmentSlot.MAINHAND) {
                chaosPillager.equipStack(slot, pillager.getEquippedStack(slot).copy());
            }
        }
        chaosPillager.equipMeleeWeapon();

        if (world.spawnEntity(chaosPillager)) {
            trySpawnRaidBoss(world, pillager);
            pillager.discard();
        }
    }

    private static void spawnChaosNearVillages(ServerWorld world) {
        if (!world.getRegistryKey().equals(World.OVERWORLD) || world.getTime() % VILLAGE_SPAWN_INTERVAL != 0) {
            return;
        }

        for (ServerPlayerEntity player : world.getPlayers()) {
            if (world.random.nextFloat() > VILLAGE_SPAWN_CHANCE) {
                continue;
            }

            Box villageBox = new Box(player.getBlockPos()).expand(VILLAGE_SCAN_RADIUS);
            List<VillagerEntity> villagers = world.getEntitiesByClass(
                    VillagerEntity.class,
                    villageBox,
                    VillagerEntity::isAlive
            );

            if (villagers.isEmpty()) {
                continue;
            }

            VillagerEntity anchorVillager = villagers.get(world.random.nextInt(villagers.size()));
            int groupSize = 2 + world.random.nextInt(3);

            for (int i = 0; i < groupSize; i++) {
                BlockPos spawnPos = findSpawnPos(world, anchorVillager.getBlockPos());
                if (spawnPos == null) {
                    continue;
                }

                ChaosPillagerEntity chaosPillager = ChaosEntities.CHAOS_PILLAGER.create(world);
                if (chaosPillager == null) {
                    continue;
                }

                chaosPillager.refreshPositionAndAngles(
                        spawnPos.getX() + 0.5D,
                        spawnPos.getY(),
                        spawnPos.getZ() + 0.5D,
                        world.random.nextFloat() * 360.0F,
                        0.0F
                );
                chaosPillager.initialize(world, world.getLocalDifficulty(spawnPos), SpawnReason.EVENT, null, null);
                world.spawnEntity(chaosPillager);
            }

            trySpawnVillageBoss(world, anchorVillager.getBlockPos());
        }
    }

    private static void trySpawnRaidBoss(ServerWorld world, PillagerEntity pillager) {
        if (!pillager.hasActiveRaid() || world.random.nextFloat() > CHAOS_BOSS_SPAWN_CHANCE) {
            return;
        }

        spawnChaosBoss(world, pillager.getBlockPos());
    }

    private static void trySpawnVillageBoss(ServerWorld world, BlockPos villageCenter) {
        if (world.random.nextFloat() > CHAOS_BOSS_SPAWN_CHANCE) {
            return;
        }

        spawnChaosBoss(world, villageCenter);
    }

    private static void spawnChaosBoss(ServerWorld world, BlockPos origin) {
        BlockPos spawnPos = findSpawnPos(world, origin);
        if (spawnPos == null) {
            return;
        }

        ChaosPillagerBossEntity boss = ChaosEntities.CHAOS_PILLAGER_BOSS.create(world);
        if (boss == null) {
            return;
        }

        boss.refreshPositionAndAngles(
                spawnPos.getX() + 0.5D,
                spawnPos.getY(),
                spawnPos.getZ() + 0.5D,
                world.random.nextFloat() * 360.0F,
                0.0F
        );
        boss.initialize(world, world.getLocalDifficulty(spawnPos), SpawnReason.EVENT, null, null);
        world.spawnEntity(boss);
    }

    private static BlockPos findSpawnPos(ServerWorld world, BlockPos villageCenter) {
        for (int attempt = 0; attempt < 8; attempt++) {
            int offsetX = randomOffset(world);
            int offsetZ = randomOffset(world);
            BlockPos target = villageCenter.add(offsetX, 0, offsetZ);
            int topY = world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, target.getX(), target.getZ());
            BlockPos spawnPos = new BlockPos(target.getX(), topY, target.getZ());

            if (world.isAir(spawnPos) && world.isAir(spawnPos.up()) && !world.isPlayerInRange(
                    spawnPos.getX() + 0.5D,
                    spawnPos.getY() + 0.5D,
                    spawnPos.getZ() + 0.5D,
                    16.0D
            )) {
                return spawnPos;
            }
        }

        return null;
    }

    private static int randomOffset(ServerWorld world) {
        int distance = MathHelper.nextInt(world.random, SPAWN_DISTANCE_MIN, SPAWN_DISTANCE_MAX);
        return world.random.nextBoolean() ? distance : -distance;
    }
}
