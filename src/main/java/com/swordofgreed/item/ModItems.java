package com.swordofgreed.item;

import com.swordofgreed.SwordOfGreedMod;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    // Tốc đánh ngang kiếm kim cương: 1.6 (4.0 - 2.4 = 1.6 -> attackSpeed = -2.4F)
    // Sát thương tổng: 1 (tay không) + 25 (GREED material) + 4 (SwordItem) = 30 DMG
    public static final Item SWORD_OF_GREED = registerItem("sword_of_greed",
            new SwordOfGreedItem(ModToolMaterials.GREED, 4, -2.4F,
                    new FabricItemSettings().fireproof().rarity(Rarity.EPIC)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(SwordOfGreedMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        SwordOfGreedMod.LOGGER.info("Dang dang ky vat pham cho " + SwordOfGreedMod.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(SWORD_OF_GREED);
        });
    }
}
