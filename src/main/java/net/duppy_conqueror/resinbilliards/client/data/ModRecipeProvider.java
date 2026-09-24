package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class ModRecipeProvider extends RecipeProvider {
    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                return Set.of(Registries.RECIPE, Registries.ADVANCEMENT);
            }

            @Override
            public void run(final BootstrapGetter registries) {
                new ModRecipeProvider(registries.get(Registries.RECIPE), registries.get(Registries.ADVANCEMENT)).buildRecipes();
            }
        };
    }

    @Override
    public void buildRecipes() {
        final List<Item> dyes = Items.DYE.asList();
        this.smeltingResultFromBase(ModItems.SMOOTH_RESIN_BLOCK, Items.RESIN_BLOCK);
        this.colorItemWithDye(dyes, Stream.concat(ModItems.STAINED_SMOOTH_RESIN_BLOCKS.asList().stream().map(DeferredHolder::get), Stream.of(ModItems.SMOOTH_RESIN_BLOCK.get())).toList(), "smooth_resin_block", RecipeCategory.BUILDING_BLOCKS);
        this.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.GOLDEN_SMOOTH_RESIN_BLOCK)
            .define('#', Items.GOLD_NUGGET)
            .define('X', ModItems.SMOOTH_RESIN_BLOCK)
            .pattern("###")
            .pattern("#X#")
            .pattern("###")
            .unlockedBy(getHasName(Items.GOLD_NUGGET), this.has(Items.GOLD_NUGGET))
            .save(this.output);

        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor -> {
            // Smooth => Smooth Labelled
            this.labelledResinBlock(ModItems.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.pick(dyeColor), ModItems.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor));

            if (dyeColor != DyeColor.WHITE) {
                // Smooth => Striped
                this.stripedResinBlock(ModItems.WHITE_STRIPED_RESIN_BLOCKS.pick(dyeColor), ModItems.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor), dyeColor);

                // Striped => Striped Labelled
                this.labelledResinBlock(ModItems.WHITE_STRIPED_RESIN_BLOCKS_LABELLED.pick(dyeColor), ModItems.WHITE_STRIPED_RESIN_BLOCKS.pick(dyeColor));
            }
        });

        this.labelledResinBlock(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED, ModItems.GOLDEN_SMOOTH_RESIN_BLOCK);
        this.stripedResinBlock(ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK, ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK, DyeColor.WHITE);
        this.labelledResinBlock(ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED, ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK);

        this.shaped(RecipeCategory.TOOLS, ModItems.SMALL_TRIANGULAR_RACK)
            .define('#', Items.STICK)
            .pattern(" #")
            .pattern("##")
            .unlockedBy(getHasName(Items.STICK), this.has(Items.STICK))
            .save(this.output);

        this.shaped(RecipeCategory.TOOLS, ModItems.MEDIUM_TRIANGULAR_RACK)
            .define('#', Items.STICK)
            .pattern(" # ")
            .pattern("###")
            .unlockedBy(getHasName(Items.STICK), this.has(Items.STICK))
            .save(this.output);

        this.shaped(RecipeCategory.TOOLS, ModItems.LARGE_TRIANGULAR_RACK)
            .define('#', Items.STICK)
            .pattern("  #")
            .pattern(" ##")
            .pattern("###")
            .unlockedBy(getHasName(Items.STICK), this.has(Items.STICK))
            .save(this.output);

        this.shaped(RecipeCategory.TOOLS, ModItems.DIAMOND_SHAPED_RACK)
            .define('#', Items.STICK)
            .pattern(" # ")
            .pattern("# #")
            .pattern(" # ")
            .unlockedBy(getHasName(Items.STICK), this.has(Items.STICK))
            .save(this.output);
    }

    @Override
    protected void colorWithDye(List<Item> dyes, List<Item> dyedItems, @Nullable Item uncoloredItem, String groupName, RecipeCategory category) {
        for (int dyeIndex = 0; dyeIndex < dyes.size(); ++dyeIndex) {
            final Item dye = dyes.get(dyeIndex);
            final Item dyedItem = dyedItems.get(dyeIndex);
            Stream<Item> sourceItems = dyedItems.stream().filter((b) -> !b.equals(dyedItem));
            if (uncoloredItem != null) {
                sourceItems = Stream.concat(sourceItems, Stream.of(uncoloredItem));
            }
            final String recipeId = ResinBilliards.MOD_ID + ":dye_" + getItemName(dyedItem);
            this.shapeless(category, dyedItem).requires(dye).requires(Ingredient.of(sourceItems)).group(groupName).unlockedBy("has_needed_dye", this.has(dye)).save(this.output, recipeId);
        }
    }

    private void stripedResinBlock(final ItemLike result, final ItemLike base, final DyeColor dyeColor) {
        this.shaped(RecipeCategory.BUILDING_BLOCKS, result)
            .define('#', Items.DYE.pick(dyeColor))
            .define('X', base)
            .pattern("#")
            .pattern("X")
            .pattern("#")
            .unlockedBy(getHasName(base), this.has(base))
            .save(this.output);
    }

    private void labelledResinBlock(final ItemLike result, final ItemLike base) {
        this.shapeless(RecipeCategory.BUILDING_BLOCKS, result)
            .requires(base).requires(Items.NAME_TAG)
            .unlockedBy(getHasName(Items.NAME_TAG), this.has(Items.NAME_TAG))
            .save(this.output);
    }
}
