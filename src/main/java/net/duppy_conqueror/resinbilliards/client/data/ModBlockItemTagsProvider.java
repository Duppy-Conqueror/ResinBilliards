package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.references.ModBlockItemIds;
import net.duppy_conqueror.resinbilliards.tags.ModBlockItemTags;
import net.duppy_conqueror.resinbilliards.utils.FunctionUtils;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.tags.BlockItemTagId;

import java.util.function.Function;

public class ModBlockItemTagsProvider extends BlockItemTagsProvider {
    public ModBlockItemTagsProvider(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
        super(tagSupplier);
    }

    protected void run() {
        ModBlockItemIds.STAINED_SMOOTH_RESIN_BLOCKS.forEach(this.tag(ModBlockItemTags.STAINED_SMOOTH_RESIN_BLOCKS)::add);
        ModBlockItemIds.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.forEach(this.tag(ModBlockItemTags.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED)::add);
        ModBlockItemIds.WHITE_STRIPED_RESIN_BLOCKS.forEach(FunctionUtils.consumeNonNullOnly(this.tag(ModBlockItemTags.STAINED_STRIPED_RESIN_BLOCKS)::add));
        ModBlockItemIds.WHITE_STRIPED_RESIN_BLOCKS_LABELLED.forEach(FunctionUtils.consumeNonNullOnly(this.tag(ModBlockItemTags.STAINED_STRIPED_RESIN_BLOCKS_LABELLED)::add));
        this.tag(ModBlockItemTags.SMOOTH_RESIN_BLOCKS)
            .add(ModBlockItemIds.SMOOTH_RESIN_BLOCK)
            .addTag(ModBlockItemTags.STAINED_SMOOTH_RESIN_BLOCKS)
            .add(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK);
        this.tag(ModBlockItemTags.SMOOTH_RESIN_BLOCKS_LABELLED)
            .addTag(ModBlockItemTags.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED)
            .add(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED);
        this.tag(ModBlockItemTags.STRIPED_RESIN_BLOCKS)
            .addTag(ModBlockItemTags.STAINED_STRIPED_RESIN_BLOCKS)
            .add(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK);
        this.tag(ModBlockItemTags.STRIPED_RESIN_BLOCKS_LABELLED)
            .addTag(ModBlockItemTags.STAINED_STRIPED_RESIN_BLOCKS_LABELLED)
            .add(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED);

        this.tag(ModBlockItemTags.STAINED_RESIN_BLOCKS)
            .addTag(ModBlockItemTags.STAINED_SMOOTH_RESIN_BLOCKS)
            .addTag(ModBlockItemTags.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED)
            .addTag(ModBlockItemTags.STAINED_STRIPED_RESIN_BLOCKS)
            .addTag(ModBlockItemTags.STAINED_STRIPED_RESIN_BLOCKS_LABELLED);

        this.tag(ModBlockItemTags.GOLDEN_RESIN_BLOCKS).add(
            ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK,
            ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK,
            ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED
        );
    }
}
