package net.acoyt.acornlib_test.impl.item;

import net.acoyt.acornlib.api.item.ItemWithSkins;
import net.acoyt.acornlib.impl.util.supporter.SupporterUtils;
import net.acoyt.acornlib_test.impl.index.tag.TestBlockTags;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;

/**
 * @author AcoYT
 */
public class RapierItem extends ItemWithSkins {
    public RapierItem(Settings settings) {
        super(settings, true, "gold");
        this.skins.add("silver");
    }

    public boolean isSupporter(PlayerEntity player) {
        return super.isSupporter(player); // You can replace this with a check for your mod
    }

    public ActionResult useOnBlock(ItemUsageContext context) {
        BlockState state = context.getWorld().getBlockState(context.getBlockPos());
        PlayerEntity player = context.getPlayer();
        if (player != null && state != null && state.isIn(TestBlockTags.SKIN_STATIONS)) {
            ItemStack stack = player.getMainHandStack();
            if (this.isSupporter(player)) {
                this.setSkin(stack, this.getNextSkin(this.getSkin(stack)));
                player.playSound(SoundEvents.BLOCK_SMITHING_TABLE_USE, 0.8F, 1.0F);
                return ActionResult.SUCCESS;
            } else {
                SupporterUtils.broadcastNonSupporterError(player);
            }
        }

        return ActionResult.FAIL;
    }

    public String getNextSkin(String current) {
        if (!this.skins.contains(current)) return this.defaultSkin;
        int ordinal = this.skins.indexOf(current);
        return this.skins.get((ordinal + 1) % this.skins.size());
    }
}
