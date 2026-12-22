package com.swordofgreed.item;

import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

public class ModToolMaterials {
    // Độ bền gấp đôi Netherite (2031 * 2 = 4062)
    // Attack damage base: 25.0f (+ 1 base player + 4 SwordItem = 30 total DMG)
    public static final ToolMaterial GREED = new ToolMaterial() {
        @Override
        public int getDurability() {
            return 4062;
        }

        @Override
        public float getMiningSpeedMultiplier() {
            return 9.0F;
        }

        @Override
        public float getAttackDamage() {
            return 25.0F;
        }

        @Override
        public int getMiningLevel() {
            return 4;
        }

        @Override
        public int getEnchantability() {
            return 22;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.ofItems(Items.GOLD_BLOCK, Items.NETHERITE_INGOT);
        }
    };
}
