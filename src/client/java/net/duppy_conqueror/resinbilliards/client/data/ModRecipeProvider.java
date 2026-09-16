package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class ModRecipeProvider extends RecipeProvider {
    protected ModRecipeProvider(final BootstrapContext<Recipe<?>> recipeOutput, final BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    public void buildRecipes() {
        final List<Item> dyes = Items.DYE.asList();
        this.smeltingResultFromBase(ModItems.SMOOTH_RESIN_BLOCK, Items.RESIN_BLOCK);
        this.colorItemWithDye(dyes, Stream.concat(ModItems.STAINED_SMOOTH_RESIN_BLOCKS.asList().stream(), Stream.of(ModItems.SMOOTH_RESIN_BLOCK)).toList(), "smooth_resin_block", RecipeCategory.BUILDING_BLOCKS);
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

    public static class ModRecipeProviderRunner extends FabricRecipeProvider {
        public ModRecipeProviderRunner(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }

        @Override
        public String getName() {
            return "ResinBilliards Mod Recipes";
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancements) {
            return new ModRecipeProvider(recipeOutput, advancements);
        }
    }
}
