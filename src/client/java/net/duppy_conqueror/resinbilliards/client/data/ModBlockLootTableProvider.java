package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        this.dropSelf(ModBlocks.SMOOTH_RESIN_BLOCK);
        ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.forEach(this::dropSelf);
        this.dropSelf(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK);

        ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.forEach(this::dropSelf);
        this.dropSelf(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED);

        ModBlocks.STAINED_STRIPED_RESIN_BLOCKS.forEach(this::dropSelf);
        this.dropSelf(ModBlocks.GOLDEN_STRIPED_RESIN_BLOCK);

        ModBlocks.STAINED_STRIPED_RESIN_BLOCKS_LABELLED.forEach(this::dropSelf);
        this.dropSelf(ModBlocks.GOLDEN_STRIPED_RESIN_BLOCK_LABELLED);
    }

    @Override
    public String getName() {
        return "Resin Billiards Block Loot Table";
    }
}
