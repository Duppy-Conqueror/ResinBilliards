package net.duppy_conqueror.resinbilliards.block;

import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.world.level.block.Block;

public class ModStrippableBlocks {
    public static void init() {

    }

    static {
        register(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK, ModBlocks.SMOOTH_RESIN_BLOCK);
        register(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.SMOOTH_RESIN_BLOCK);
        register(ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK, ModBlocks.SMOOTH_RESIN_BLOCK);
        register(ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED, ModBlocks.SMOOTH_RESIN_BLOCK);
    }

    private static void register(final Block input, final Block stripped) {
        StrippableBlockRegistry.register(input, stripped);
    }
}
