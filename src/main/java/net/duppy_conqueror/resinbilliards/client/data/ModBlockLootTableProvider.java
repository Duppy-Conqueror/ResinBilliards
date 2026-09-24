package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.utils.FunctionUtils;

import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(LootTableSubProvider.Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    public void generate() {
        this.dropSelf(ModBlocks.SMOOTH_RESIN_BLOCK.get());
        ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.forEach(db -> this.dropSelf(db.get()));
        this.dropSelf(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK.get());

        ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.forEach(db -> this.dropSelf(db.get()));
        this.dropSelf(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED.get());

        ModBlocks.WHITE_STRIPED_RESIN_BLOCKS.forEach(FunctionUtils.consumeNonNullOnly(db -> this.dropSelf(db.get())));
        this.dropSelf(ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK.get());

        ModBlocks.WHITE_STRIPED_RESIN_BLOCKS_LABELLED.forEach(FunctionUtils.consumeNonNullOnly(db -> this.dropSelf(db.get())));
        this.dropSelf(ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    public String getName() {
        return "Resin Billiards Block Loot Table";
    }
}
