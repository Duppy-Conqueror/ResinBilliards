package net.duppy_conqueror.resinbilliards.block;

import net.duppy_conqueror.resinbilliards.tags.ModBlockItemTags;

import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.component.BlockTransformer.BlockTransformData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;

public class ModTransformableBlocks {
    public static void init() {

    }

    static {
        BlockTransformerHelper.registerAxe(
            BlockTransformData.builder(
                    RuleBasedStateProvider.builder()
                        .ifTrueThenProvide(BlockPredicate.matchesTag(ModBlockItemTags.GOLDEN_RESIN_BLOCKS.block()), ModBlocks.SMOOTH_RESIN_BLOCK)
                        .build()
                )
                .sound(SoundEvents.AXE_SCRAPE)
                .particle(BlockTransformer.TransformParticle.SCRAPE)
                .build()
        );
    }
}
