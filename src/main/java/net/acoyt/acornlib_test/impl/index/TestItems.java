package net.acoyt.acornlib_test.impl.index;

import net.acoyt.acornlib.api.registrants.ItemRegistrant;
import net.acoyt.acornlib_test.impl.TestMod;
import net.acoyt.acornlib_test.impl.index.data.TestDamageTypes;
import net.acoyt.acornlib_test.impl.item.RapierItem;
import net.acoyt.acornlib_test.impl.util.ApplyDamageConsumeEffect;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;

/**
 * @author AcoYT
 */
public interface TestItems {
    ItemRegistrant ITEMS = new ItemRegistrant(TestMod.MOD_ID);

    Item CAT_TREATS = ITEMS.register("cat_treats", Item::new, new Item.Settings()
            .food(new FoodComponent.Builder()
                            .nutrition(1)
                            .saturationModifier(0.2F)
                            .build(),
                    ConsumableComponent.builder()
                            .consumeEffect(new ApplyDamageConsumeEffect(TestDamageTypes.CAT_TREATS, 3))
                            .build()
            )
    );

    Item RAPIER = ITEMS.register("rapier", RapierItem::new, new Item.Settings()
            .sword(ToolMaterial.NETHERITE, 2.0F, -2.6F)
            .fireproof());

    static void init() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(TestItems::addFoodEntries);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(TestItems::addCombatEntries);
    }

    private static void addFoodEntries(FabricItemGroupEntries entries) {
        entries.add(CAT_TREATS);
    }

    private static void addCombatEntries(FabricItemGroupEntries entries) {
        entries.addAfter(Items.MACE, RAPIER);
    }
}
