package net.duppy_conqueror.resinbilliards.tags;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTagId;

public class ModBlockItemTags {
    public static final BlockItemTagId SMOOTH_RESIN_BLOCKS = create("smooth_resin_blocks");
    public static final BlockItemTagId SMOOTH_RESIN_BLOCKS_LABELLED = create("smooth_resin_blocks_labelled");
    public static final BlockItemTagId STRIPED_RESIN_BLOCKS = create("striped_resin_blocks");
    public static final BlockItemTagId STRIPED_RESIN_BLOCKS_LABELLED = create("striped_resin_blocks_labelled");

    public static final BlockItemTagId STAINED_SMOOTH_RESIN_BLOCKS = create("stained_smooth_resin_blocks");
    public static final BlockItemTagId STAINED_SMOOTH_RESIN_BLOCKS_LABELLED = create("stained_smooth_resin_blocks_labelled");
    public static final BlockItemTagId STAINED_STRIPED_RESIN_BLOCKS = create("stained_striped_resin_blocks");
    public static final BlockItemTagId STAINED_STRIPED_RESIN_BLOCKS_LABELLED = create("stained_striped_resin_blocks_labelled");

    public static final BlockItemTagId STAINED_RESIN_BLOCKS = create("stained_resin_blocks");

    public static final BlockItemTagId GOLDEN_RESIN_BLOCKS = create("golden_resin_blocks");

    private static BlockItemTagId create(final String name) {
        final Identifier tagId = Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, name);
        return BlockItemTagId.create(tagId, tagId);
    }
}
