package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.references.ModBlockItemIds;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Strippable;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    protected ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        final Builder<Strippable, Block> strippables =  builder(NeoForgeDataMaps.STRIPPABLES);
        strippables.add(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK.block(), new Strippable(ModBlocks.SMOOTH_RESIN_BLOCK.get()), false);
        strippables.add(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED.block(), new Strippable(ModBlocks.SMOOTH_RESIN_BLOCK.get()), false);
        strippables.add(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK.block(), new Strippable(ModBlocks.SMOOTH_RESIN_BLOCK.get()), false);
        strippables.add(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED.block(), new Strippable(ModBlocks.SMOOTH_RESIN_BLOCK.get()), false);
    }
}
