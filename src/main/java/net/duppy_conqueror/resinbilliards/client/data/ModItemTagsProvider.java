package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.references.ModItemIds;
import net.duppy_conqueror.resinbilliards.tags.ModBlockItemTags;
import net.duppy_conqueror.resinbilliards.tags.ModItemTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagAppender;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, ResinBilliards.MOD_ID);
    }

    protected BlockItemTagAppender<Item> tag(final TagKey<Item> tag) {
        return new BlockItemTagAppender<>(super.tag(tag)) {
            @Override
            protected ResourceKey<Item> convertElement(final BlockItemId element) {
                return element.item();
            }
        };
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        new ModBlockItemTagsProvider(tagId -> BlockItemTagsProvider.wrapForItems(this.tag(tagId.item()))).run();

        this.tag(ModItemTags.RACKS)
            .add(ModItemIds.SMALL_TRIANGULAR_RACK)
            .add(ModItemIds.MEDIUM_TRIANGULAR_RACK)
            .add(ModItemIds.LARGE_TRIANGULAR_RACK)
            .add(ModItemIds.DIAMOND_SHAPED_RACK);

        this.tag(ModItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT_REGULAR_FRICTION)
            .addTag(ModBlockItemTags.SMOOTH_RESIN_BLOCKS.item())
            .addTag(ModBlockItemTags.SMOOTH_RESIN_BLOCKS_LABELLED.item())
            .addTag(ModBlockItemTags.STRIPED_RESIN_BLOCKS.item())
            .addTag(ModBlockItemTags.STRIPED_RESIN_BLOCKS_LABELLED.item());

        this.tag(ModItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT_EXTRA_SLIDING);

        this.tag(ItemTags.SULFUR_CUBE_SWALLOWABLE)
            .addTag(ModItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT_REGULAR_FRICTION)
            .addTag(ModItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT_EXTRA_SLIDING);
    }
}
