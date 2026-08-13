package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.client.data.model.ModMaterials;
import net.duppy_conqueror.resinbilliards.client.data.model.ModModelTemplates;
import net.duppy_conqueror.resinbilliards.client.data.model.ModTextureSlots;
import net.duppy_conqueror.resinbilliards.mixin.BlockModelGeneratorsAccessor;
import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, ResinBilliards.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        this.generateBlockStateModels(blockModels);
        this.generateItemModels(itemModels);
    }

    private void generateBlockStateModels(BlockModelGenerators generators) {
        // Smooth Resin Block
        generators.createTrivialCube(ModBlocks.SMOOTH_RESIN_BLOCK.get());

        // Stained Smooth Resin Blocks
        ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.forEach(db -> generators.createTrivialCube(db.get()));

        // Golden Smooth Resin Block
        generators.createTrivialCube(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK.get());

        // Stained Smooth Resin Blocks, Labelled
        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor ->
            generateSmoothResinBlocksLabelled(generators,
                ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.pick(dyeColor).get(),
                ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor).get(),
                SMOOTH_LABELS.pick(dyeColor)
            )
        );

        // Golden Smooth Resin Block, Labelled
        generateSmoothResinBlocksLabelled(generators,
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED.get(),
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK.get(),
            ModMaterials.LABEL_BEE
        );

        // White-striped Resin Blocks
        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor -> {
            if (dyeColor != DyeColor.WHITE) {
                generateStripedResinBlocks(generators,
                    ModBlocks.WHITE_STRIPED_RESIN_BLOCKS.pick(dyeColor).get(),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor).get(),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white().get()
                );
            }
        });

        // White-striped Golden Resin Block
        generateStripedResinBlocks(generators,
            ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK.get(),
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK.get(),
            ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white().get()
        );

        // White-striped Resin Blocks, Labelled
        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor -> {
            if (dyeColor != DyeColor.WHITE) {
                generateStripedResinBlocksLabelled(generators,
                    ModBlocks.WHITE_STRIPED_RESIN_BLOCKS_LABELLED.pick(dyeColor).get(),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor).get(),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white().get(),
                    WHITE_STRIPED_LABELS.pick(dyeColor)
                );
            }
        });

        // White-striped Golden Resin Blocks, Labelled
        generateStripedResinBlocksLabelled(generators,
            ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED.get(),
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK.get(),
            ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white().get(),
            ModMaterials.LABEL_SNOUT
        );
    }

    private void generateItemModels(ItemModelGenerators generators) {
        generators.generateFlatItem(ModItems.SMALL_TRIANGULAR_RACK.get(), ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(ModItems.MEDIUM_TRIANGULAR_RACK.get(), ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(ModItems.LARGE_TRIANGULAR_RACK.get(), ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(ModItems.DIAMOND_SHAPED_RACK.get(), ModelTemplates.FLAT_ITEM);
    }

    private void generateSmoothResinBlocksLabelled(BlockModelGenerators generators, final Block block, final Block baseTextureBlock, final Material label) {
        final Material baseTexture = TextureMapping.getBlockTexture(baseTextureBlock);
        final TextureMapping textures = new TextureMapping()
            .put(TextureSlot.ALL, baseTexture)
            .put(ModTextureSlots.LABEL, label);
        final Identifier modelId = ModModelTemplates.STAINED_SMOOTH_RESIN_BLOCK_LABELLED.create(block, textures, generators.modelOutput);
        generators.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(block, BlockModelGenerators.plainVariant(modelId)).with(BlockModelGeneratorsAccessor.ROTATION_FACING())
        );
    }

    private void generateStripedResinBlocks(BlockModelGenerators generators, final Block block, final Block sideTextureBlock, final Block stripeTextureBlock) {
        final Material sideTexture = TextureMapping.getBlockTexture(sideTextureBlock);
        final Material stripeTexture = TextureMapping.getBlockTexture(stripeTextureBlock);
        final TextureMapping textures = new TextureMapping()
            .put(TextureSlot.SIDE, sideTexture)
            .put(ModTextureSlots.STRIPE, stripeTexture);
        final Identifier modelId = ModModelTemplates.STAINED_STRIPED_RESIN_BLOCK.create(block, textures, generators.modelOutput);
        final MultiVariant variant = BlockModelGenerators.plainVariant(modelId);
        generators.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(block, variant).with(BlockModelGeneratorsAccessor.createRotatedPillar())
        );
    }

    private void generateStripedResinBlocksLabelled(BlockModelGenerators generators, final Block block, final Block sideTextureBlock, final Block stripeTextureBlock, final Material label) {
        final Material sideTexture = TextureMapping.getBlockTexture(sideTextureBlock);
        final Material stripeTexture = TextureMapping.getBlockTexture(stripeTextureBlock);
        final TextureMapping textures = new TextureMapping()
            .put(TextureSlot.SIDE, sideTexture)
            .put(ModTextureSlots.STRIPE, stripeTexture)
            .put(ModTextureSlots.LABEL, label);
        final Identifier modelId = ModModelTemplates.STAINED_STRIPED_RESIN_BLOCK_LABELLED.create(block, textures, generators.modelOutput);
        final MultiVariant variant = BlockModelGenerators.plainVariant(modelId);
        generators.blockStateOutput.accept(
            MultiVariantGenerator.dispatch(block, variant).with(BlockModelGeneratorsAccessor.ROTATION_FACING())
        );
    }

    @Override
    public String getName() {
        return "Resin Billiards Models";
    }

    private static final ColorCollection<Material> SMOOTH_LABELS = ColorUtils.createColorCollection(
        ModMaterials.LABEL_CROSS, ModMaterials.LABEL_HAPPY_GHAST, ModMaterials.LABEL_SKULL, ModMaterials.LABEL_8,
        ModMaterials.LABEL_7, ModMaterials.LABEL_3, ModMaterials.LABEL_5, ModMaterials.LABEL_1,
        ModMaterials.LABEL_CREEPER, ModMaterials.LABEL_6, ModMaterials.LABEL_GUARDIAN, ModMaterials.LABEL_ALLAY,
        ModMaterials.LABEL_2, ModMaterials.LABEL_4, ModMaterials.LABEL_ENDERMAN, ModMaterials.LABEL_SHEEP
    );

    private static final ColorCollection<Material> WHITE_STRIPED_LABELS = ColorUtils.createColorCollection(
        null, ModMaterials.LABEL_GHAST, ModMaterials.LABEL_CREAKING, ModMaterials.LABEL_WITHER,
        ModMaterials.LABEL_15, ModMaterials.LABEL_11, ModMaterials.LABEL_13, ModMaterials.LABEL_9,
        ModMaterials.LABEL_SLIME, ModMaterials.LABEL_14, ModMaterials.LABEL_WARDEN, ModMaterials.LABEL_AXOLOTL,
        ModMaterials.LABEL_10, ModMaterials.LABEL_12, ModMaterials.LABEL_ENDERDRAGON, ModMaterials.LABEL_PIG
    );
}
