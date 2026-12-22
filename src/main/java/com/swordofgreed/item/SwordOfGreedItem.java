package com.swordofgreed.item;

import com.swordofgreed.registry.ModParticles;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.world.World;

public class SwordOfGreedItem extends SwordItem {
    public SwordOfGreedItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, world, entity, slot, selected);

        if (world.isClient && entity instanceof PlayerEntity player) {
            boolean isHolding = selected || player.getOffHandStack() == stack;
            if (isHolding && world.random.nextFloat() < 0.35f) {
                double angle = (player.age * 0.2) % (Math.PI * 2);
                double radius = 0.85;
                double yOffset = 1.0 + Math.sin(player.age * 0.1) * 0.25;

                world.addParticle(
                    ModParticles.GOLD_EMERALD_SPARKLE,
                    player.getX() + Math.cos(angle) * radius,
                    player.getY() + yOffset,
                    player.getZ() + Math.sin(angle) * radius,
                    0, 0.02, 0
                );
            }
        }
    }
}
