package org.mdis.chaos_gates_mod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.world.World;

public class ChaosPillagerBossEntity extends ChaosPillagerEntity {
    public ChaosPillagerBossEntity(EntityType<? extends ChaosPillagerBossEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public void equipMeleeWeapon() {
        this.equipStack(EquipmentSlot.MAINHAND, new ItemStack(Items.DIAMOND_SWORD));
    }

    @Override
    protected net.minecraft.util.Identifier getLootTableId() {
        return new net.minecraft.util.Identifier("chaos_gates_mod", "entities/chaos_boss");
    }
}
