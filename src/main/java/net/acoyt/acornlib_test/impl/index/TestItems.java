package net.acoyt.acornlib_test.impl.index;

import net.acoyt.acornlib.api.registrants.ItemRegistrant;
import net.acoyt.acornlib_test.impl.TestMod;
import net.acoyt.acornlib_test.impl.index.data.TestDamageTypes;
import net.acoyt.acornlib_test.impl.util.ApplyDamageConsumeEffect;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;

/**
 * @author AcoYT
 */
public interface TestItems {
    ItemRegistrant ITEMS = new ItemRegistrant(TestMod.MOD_ID);

    Item CAT_TREATS = ITEMS.register("cat_treats", Item::new, new Item.Settings()
            .food(new FoodComponent.Builder().nutrition(1).saturationModifier(0.2F).build(),
                    ConsumableComponent.builder().consumeEffect(new ApplyDamageConsumeEffect(TestDamageTypes.CAT_TREATS, 3)).build()));

    static void init() {}
}
