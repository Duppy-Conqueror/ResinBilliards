package net.duppy_conqueror.resinbilliards.block;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.mixin.BlockAccessor;
import net.duppy_conqueror.resinbilliards.references.ModBlockItemIds;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;

import net.minecraft.core.Direction;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ResinBilliards.MOD_ID);

    public static final DeferredBlock<Block> SMOOTH_RESIN_BLOCK;

    public static final DeferredBlock<Block> WHITE_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> LIGHT_GRAY_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> GRAY_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> BLACK_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> BROWN_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> RED_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> ORANGE_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> YELLOW_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> LIME_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> GREEN_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> CYAN_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> LIGHT_BLUE_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> BLUE_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> PURPLE_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> MAGENTA_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> PINK_SMOOTH_RESIN_BLOCK;
    public static final DeferredBlock<Block> GOLDEN_SMOOTH_RESIN_BLOCK;

    public static final DeferredBlock<Block> WHITE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> GRAY_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> BLACK_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> BROWN_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> RED_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> ORANGE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> YELLOW_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> LIME_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> GREEN_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> CYAN_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> BLUE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> PURPLE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> PINK_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED;

    public static final DeferredBlock<Block> WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_GRAY_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_BLACK_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_BROWN_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_RED_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_ORANGE_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_YELLOW_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_LIME_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_GREEN_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_CYAN_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_BLUE_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_PURPLE_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_MAGENTA_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_PINK_RESIN_BLOCK;
    public static final DeferredBlock<Block> WHITE_STRIPED_GOLDEN_RESIN_BLOCK;

    public static final DeferredBlock<Block> WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED;
    public static final DeferredBlock<Block> WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED;

    public static final ColorCollection<DeferredBlock<Block>> STAINED_SMOOTH_RESIN_BLOCKS;
    public static final ColorCollection<DeferredBlock<Block>> STAINED_SMOOTH_RESIN_BLOCKS_LABELLED;
    public static final ColorCollection<DeferredBlock<Block>> WHITE_STRIPED_RESIN_BLOCKS;
    public static final ColorCollection<DeferredBlock<Block>> WHITE_STRIPED_RESIN_BLOCKS_LABELLED;

    static {
        SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.SMOOTH_RESIN_BLOCK, Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.RESIN)
        );

        WHITE_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.WHITE));
        LIGHT_GRAY_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.LIGHT_GRAY_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.LIGHT_GRAY));
        GRAY_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.GRAY_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.GRAY));
        BLACK_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.BLACK_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.BLACK));
        BROWN_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.BROWN_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.BROWN));
        RED_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.RED_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.RED));
        ORANGE_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.ORANGE_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.ORANGE));
        YELLOW_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.YELLOW_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.YELLOW));
        LIME_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.LIME_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.LIME));
        GREEN_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.GREEN_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.GREEN));
        CYAN_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.CYAN_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.CYAN));
        LIGHT_BLUE_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.LIGHT_BLUE_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.LIGHT_BLUE));
        BLUE_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.BLUE_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.BLUE));
        PURPLE_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.PURPLE_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.PURPLE));
        MAGENTA_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.MAGENTA_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.MAGENTA));
        PINK_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.PINK_SMOOTH_RESIN_BLOCK, Block::new, dyedResinBlockProperties(DyeColor.PINK));
        GOLDEN_SMOOTH_RESIN_BLOCK = registerBlock(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK, Block::new, goldenResinBlockProperties());

        WHITE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.WHITE));
        LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.LIGHT_GRAY));
        GRAY_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.GRAY_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.GRAY));
        BLACK_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.BLACK_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.BLACK));
        BROWN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.BROWN_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.BROWN));
        RED_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.RED_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.RED));
        ORANGE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.ORANGE_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.ORANGE));
        YELLOW_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.YELLOW_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.YELLOW));
        LIME_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.LIME_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.LIME));
        GREEN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.GREEN_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.GREEN));
        CYAN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.CYAN_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.CYAN));
        LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.LIGHT_BLUE));
        BLUE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.BLUE_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.BLUE));
        PURPLE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.PURPLE_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.PURPLE));
        MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.MAGENTA));
        PINK_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.PINK_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.PINK));
        GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), goldenResinBlockProperties());

        WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.LIGHT_GRAY));
        WHITE_STRIPED_GRAY_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_GRAY_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.GRAY));
        WHITE_STRIPED_BLACK_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_BLACK_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.BLACK));
        WHITE_STRIPED_BROWN_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_BROWN_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.BROWN));
        WHITE_STRIPED_RED_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_RED_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.RED));
        WHITE_STRIPED_ORANGE_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_ORANGE_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.ORANGE));
        WHITE_STRIPED_YELLOW_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_YELLOW_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.YELLOW));
        WHITE_STRIPED_LIME_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_LIME_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.LIME));
        WHITE_STRIPED_GREEN_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_GREEN_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.GREEN));
        WHITE_STRIPED_CYAN_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_CYAN_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.CYAN));
        WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.LIGHT_BLUE));
        WHITE_STRIPED_BLUE_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_BLUE_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.BLUE));
        WHITE_STRIPED_PURPLE_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_PURPLE_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.PURPLE));
        WHITE_STRIPED_MAGENTA_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_MAGENTA_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.MAGENTA));
        WHITE_STRIPED_PINK_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_PINK_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), dyedResinBlockProperties(DyeColor.PINK));
        WHITE_STRIPED_GOLDEN_RESIN_BLOCK = registerBlock(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK, rotatedPillarBlockFactory(Direction.Axis.X), goldenResinBlockProperties());

        WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.LIGHT_GRAY));
        WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.GRAY));
        WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.BLACK));
        WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.BROWN));
        WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.RED));
        WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.ORANGE));
        WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.YELLOW));
        WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.LIME));
        WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.GREEN));
        WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.CYAN));
        WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.LIGHT_BLUE));
        WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.BLUE));
        WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.PURPLE));
        WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.MAGENTA));
        WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), dyedResinBlockProperties(DyeColor.PINK));
        WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED = registerBlock(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED, simpleDirectionalBlockFactory(Direction.UP), goldenResinBlockProperties());

        STAINED_SMOOTH_RESIN_BLOCKS = ColorUtils.createColorCollection(
            WHITE_SMOOTH_RESIN_BLOCK, LIGHT_GRAY_SMOOTH_RESIN_BLOCK, GRAY_SMOOTH_RESIN_BLOCK, BLACK_SMOOTH_RESIN_BLOCK,
            BROWN_SMOOTH_RESIN_BLOCK, RED_SMOOTH_RESIN_BLOCK, ORANGE_SMOOTH_RESIN_BLOCK, YELLOW_SMOOTH_RESIN_BLOCK,
            LIME_SMOOTH_RESIN_BLOCK, GREEN_SMOOTH_RESIN_BLOCK, CYAN_SMOOTH_RESIN_BLOCK, LIGHT_BLUE_SMOOTH_RESIN_BLOCK,
            BLUE_SMOOTH_RESIN_BLOCK, PURPLE_SMOOTH_RESIN_BLOCK, MAGENTA_SMOOTH_RESIN_BLOCK, PINK_SMOOTH_RESIN_BLOCK
        );

        STAINED_SMOOTH_RESIN_BLOCKS_LABELLED = ColorUtils.createColorCollection(
            WHITE_SMOOTH_RESIN_BLOCK_LABELLED, LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED, GRAY_SMOOTH_RESIN_BLOCK_LABELLED, BLACK_SMOOTH_RESIN_BLOCK_LABELLED,
            BROWN_SMOOTH_RESIN_BLOCK_LABELLED, RED_SMOOTH_RESIN_BLOCK_LABELLED, ORANGE_SMOOTH_RESIN_BLOCK_LABELLED, YELLOW_SMOOTH_RESIN_BLOCK_LABELLED,
            LIME_SMOOTH_RESIN_BLOCK_LABELLED, GREEN_SMOOTH_RESIN_BLOCK_LABELLED, CYAN_SMOOTH_RESIN_BLOCK_LABELLED, LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED,
            BLUE_SMOOTH_RESIN_BLOCK_LABELLED, PURPLE_SMOOTH_RESIN_BLOCK_LABELLED, MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED, PINK_SMOOTH_RESIN_BLOCK_LABELLED
        );

        WHITE_STRIPED_RESIN_BLOCKS = ColorUtils.createColorCollection(
            null, WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK, WHITE_STRIPED_GRAY_RESIN_BLOCK, WHITE_STRIPED_BLACK_RESIN_BLOCK,
            WHITE_STRIPED_BROWN_RESIN_BLOCK, WHITE_STRIPED_RED_RESIN_BLOCK, WHITE_STRIPED_ORANGE_RESIN_BLOCK, WHITE_STRIPED_YELLOW_RESIN_BLOCK,
            WHITE_STRIPED_LIME_RESIN_BLOCK, WHITE_STRIPED_GREEN_RESIN_BLOCK, WHITE_STRIPED_CYAN_RESIN_BLOCK, WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK,
            WHITE_STRIPED_BLUE_RESIN_BLOCK, WHITE_STRIPED_PURPLE_RESIN_BLOCK, WHITE_STRIPED_MAGENTA_RESIN_BLOCK, WHITE_STRIPED_PINK_RESIN_BLOCK
        );

        WHITE_STRIPED_RESIN_BLOCKS_LABELLED = ColorUtils.createColorCollection(
            null, WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED, WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED, WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED,
            WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED, WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED, WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED, WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED,
            WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED, WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED, WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED, WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED,
            WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED, WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED, WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED, WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED
        );
    }

    public static void init(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }

    private static DeferredBlock<Block> registerBlock(final BlockItemId blockItemId, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        return registerBlock(blockItemId.block(), blockFactory, properties);
    }

    private static DeferredBlock<Block> registerBlock(final ResourceKey<Block> blockResourceKey, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        return BLOCKS.registerBlock(blockResourceKey.identifier().getPath(), blockFactory, () -> properties);
    }

    private static Function<BlockBehaviour.Properties, Block> rotatedPillarBlockFactory(final Direction.@Nullable Axis defaultAxis) {
        if (defaultAxis == null) {
            return RotatedPillarBlock::new;
        }
        return (properties) -> {
            final Block ret = new RotatedPillarBlock(properties);
            ((BlockAccessor) ret).resinbilliards$registerDefaultState(ret.defaultBlockState().setValue(RotatedPillarBlock.AXIS, defaultAxis));
            return ret;
        };
    }

    private static Function<BlockBehaviour.Properties, Block> simpleDirectionalBlockFactory(final @Nullable Direction defaultFacing) {
        if (defaultFacing == null) {
            return SimpleDirectionalBlock::new;
        }
        return (properties) -> new SimpleDirectionalBlock(properties, defaultFacing);
    }

    private static BlockBehaviour.Properties dyedResinBlockProperties(final DyeColor dyeColor) {
        return BlockBehaviour.Properties.of().mapColor(dyeColor).instrument(NoteBlockInstrument.BASEDRUM).sound(SoundType.RESIN);
    }

    private static BlockBehaviour.Properties goldenResinBlockProperties() {
        return BlockBehaviour.Properties.of()
            .mapColor(MapColor.GOLD)
            .instrument(NoteBlockInstrument.BELL)
            .sound(SoundType.RESIN);
    }
}
