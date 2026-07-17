package net.duppy_conqueror.resinbilliards.client.data;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.client.data.model.ModMaterials;
import net.duppy_conqueror.resinbilliards.client.data.model.ModModelTemplates;
import net.duppy_conqueror.resinbilliards.client.data.model.ModTextureSlots;
import net.duppy_conqueror.resinbilliards.client.mixin.BlockModelGeneratorsAccessor;
import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generators) {
        // Smooth Resin Block
        generators.createTrivialCube(ModBlocks.SMOOTH_RESIN_BLOCK);

        // Stained Smooth Resin Blocks
        ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.forEach(generators::createTrivialCube);

        // Golden Smooth Resin Block
        generators.createTrivialCube(ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK);

        // Stained Smooth Resin Blocks, Labelled
        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor ->
            generateSmoothResinBlocksLabelled(generators,
                ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.pick(dyeColor),
                ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor),
                SMOOTH_LABELS.pick(dyeColor)
            )
        );

        // Golden Smooth Resin Block, Labelled
        generateSmoothResinBlocksLabelled(generators,
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK,
            ModMaterials.LABEL_BEE
        );

        // White-striped Resin Blocks
        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor -> {
            if (dyeColor != DyeColor.WHITE) {
                generateStripedResinBlocks(generators,
                    ModBlocks.WHITE_STRIPED_RESIN_BLOCKS.pick(dyeColor),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white()
                );
            }
        });

        // White-striped Golden Resin Block
        generateStripedResinBlocks(generators,
            ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK,
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK,
            ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white()
        );

        // White-striped Resin Blocks, Labelled
        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(dyeColor -> {
            if (dyeColor != DyeColor.WHITE) {
                generateStripedResinBlocksLabelled(generators,
                    ModBlocks.WHITE_STRIPED_RESIN_BLOCKS_LABELLED.pick(dyeColor),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor),
                    ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white(),
                    WHITE_STRIPED_LABELS.pick(dyeColor)
                );
            }
        });

        // White-striped Golden Resin Blocks, Labelled
        generateStripedResinBlocksLabelled(generators,
            ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED,
            ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK,
            ModBlocks.STAINED_SMOOTH_RESIN_BLOCKS.white(),
            ModMaterials.LABEL_SNOUT
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators generators) {
        generators.generateFlatItem(ModItems.SMALL_TRIANGULAR_RACK, ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(ModItems.MEDIUM_TRIANGULAR_RACK, ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(ModItems.LARGE_TRIANGULAR_RACK, ModelTemplates.FLAT_ITEM);
        generators.generateFlatItem(ModItems.DIAMOND_SHAPED_RACK, ModelTemplates.FLAT_ITEM);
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
