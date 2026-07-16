package net.duppy_conqueror.resinbilliards.cauldron;

import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.duppy_conqueror.resinbilliards.tags.ModBlockItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.core.cauldron.CauldronInteractions;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;

import static net.duppy_conqueror.resinbilliards.mixin.CauldronInteractionAccessor.DispatcherAccessor;

public class ModCauldronInteractions {
    static {
        final DispatcherAccessor waterCauldronInteractions = (DispatcherAccessor) CauldronInteractions.WATER;
        waterCauldronInteractions.resinbilliards$put(ModBlockItemTags.STAINED_RESIN_BLOCKS.item(), undyeInteraction(ModItems.SMOOTH_RESIN_BLOCK));
        waterCauldronInteractions.resinbilliards$put(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED, undyeInteraction(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK));
        waterCauldronInteractions.resinbilliards$put(ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK, undyeInteraction(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK));
        waterCauldronInteractions.resinbilliards$put(ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED, undyeInteraction(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK));
    }

    public static void init() {

    }

    private static CauldronInteraction undyeInteraction(final Item resultItem) {
        return (final BlockState state, final Level level, final BlockPos pos, final Player player, final InteractionHand hand, final ItemStack itemInHand) -> {
            if (!level.isClientSide()) {
                player.setItemInHand(hand, ItemUtils.createFilledResult(itemInHand, player, new ItemStack(resultItem)));
                player.awardStat(Stats.USE_CAULDRON);
                player.awardStat(Stats.ITEM_USED.get(itemInHand.getItem()));
                LayeredCauldronBlock.lowerFillLevel(state, level, pos);
            }
            return InteractionResult.SUCCESS;
        };
    }
}
