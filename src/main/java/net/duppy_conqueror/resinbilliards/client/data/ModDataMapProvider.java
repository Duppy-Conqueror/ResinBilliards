package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.tags.ModBlockItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Transformable;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        final Builder<Transformable, Block> transformables =  builder(NeoForgeDataMaps.TRANSFORMABLES);
        transformables.add(ModBlockItemTags.GOLDEN_RESIN_BLOCKS.block(), Transformable.axe(axeScrapables()), false);
    }

    private static BlockTransformer.BlockTransformData axeScrapables() {
        return BlockTransformer.BlockTransformData.builder(
            RuleBasedStateProvider.builder()
                .ifTrueThenProvide(BlockPredicate.matchesTag(ModBlockItemTags.GOLDEN_RESIN_BLOCKS.block()), ModBlocks.SMOOTH_RESIN_BLOCK.get())
                .build()
        )
        .sound(SoundEvents.AXE_SCRAPE)
        .particle(BlockTransformer.TransformParticle.SCRAPE)
        .build();
    }
}
