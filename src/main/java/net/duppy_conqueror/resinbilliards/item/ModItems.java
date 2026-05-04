package net.duppy_conqueror.resinbilliards.item;

import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.component.ModDataComponents;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.references.ModBlockItemIds;
import net.duppy_conqueror.resinbilliards.references.ModItemIds;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;
import net.duppy_conqueror.resinbilliards.utils.RackContentsUtils;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ModItems {
    public static final Item SMOOTH_RESIN_BLOCK;

    public static final Item WHITE_SMOOTH_RESIN_BLOCK;
    public static final Item LIGHT_GRAY_SMOOTH_RESIN_BLOCK;
    public static final Item GRAY_SMOOTH_RESIN_BLOCK;
    public static final Item BLACK_SMOOTH_RESIN_BLOCK;
    public static final Item BROWN_SMOOTH_RESIN_BLOCK;
    public static final Item RED_SMOOTH_RESIN_BLOCK;
    public static final Item ORANGE_SMOOTH_RESIN_BLOCK;
    public static final Item YELLOW_SMOOTH_RESIN_BLOCK;
    public static final Item LIME_SMOOTH_RESIN_BLOCK;
    public static final Item GREEN_SMOOTH_RESIN_BLOCK;
    public static final Item CYAN_SMOOTH_RESIN_BLOCK;
    public static final Item LIGHT_BLUE_SMOOTH_RESIN_BLOCK;
    public static final Item BLUE_SMOOTH_RESIN_BLOCK;
    public static final Item PURPLE_SMOOTH_RESIN_BLOCK;
    public static final Item MAGENTA_SMOOTH_RESIN_BLOCK;
    public static final Item PINK_SMOOTH_RESIN_BLOCK;
    public static final Item GOLDEN_SMOOTH_RESIN_BLOCK;

    public static final Item WHITE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item GRAY_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item BLACK_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item BROWN_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item RED_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item ORANGE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item YELLOW_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item LIME_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item GREEN_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item CYAN_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item BLUE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item PURPLE_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item PINK_SMOOTH_RESIN_BLOCK_LABELLED;
    public static final Item GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED;

    public static final Item WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_GRAY_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_BLACK_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_BROWN_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_RED_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_ORANGE_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_YELLOW_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_LIME_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_GREEN_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_CYAN_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_BLUE_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_PURPLE_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_MAGENTA_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_PINK_RESIN_BLOCK;
    public static final Item WHITE_STRIPED_GOLDEN_RESIN_BLOCK;

    public static final Item WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED;
    public static final Item WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED;

    public static final ColorCollection<Item> STAINED_SMOOTH_RESIN_BLOCKS;
    public static final ColorCollection<Item> STAINED_SMOOTH_RESIN_BLOCKS_LABELLED;
    public static final ColorCollection<Item> WHITE_STRIPED_RESIN_BLOCKS;
    public static final ColorCollection<Item> WHITE_STRIPED_RESIN_BLOCKS_LABELLED;

    public static final Item SMALL_TRIANGULAR_RACK;
    public static final Item MEDIUM_TRIANGULAR_RACK;
    public static final Item LARGE_TRIANGULAR_RACK;
    public static final Item DIAMOND_SHAPED_RACK;

    static {
        SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.SMOOTH_RESIN_BLOCK, ModBlocks.SMOOTH_RESIN_BLOCK);

        WHITE_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_SMOOTH_RESIN_BLOCK, ModBlocks.WHITE_SMOOTH_RESIN_BLOCK);
        LIGHT_GRAY_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.LIGHT_GRAY_SMOOTH_RESIN_BLOCK, ModBlocks.LIGHT_GRAY_SMOOTH_RESIN_BLOCK);
        GRAY_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.GRAY_SMOOTH_RESIN_BLOCK, ModBlocks.GRAY_SMOOTH_RESIN_BLOCK);
        BLACK_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.BLACK_SMOOTH_RESIN_BLOCK, ModBlocks.BLACK_SMOOTH_RESIN_BLOCK);
        BROWN_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.BROWN_SMOOTH_RESIN_BLOCK, ModBlocks.BROWN_SMOOTH_RESIN_BLOCK);
        RED_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.RED_SMOOTH_RESIN_BLOCK, ModBlocks.RED_SMOOTH_RESIN_BLOCK);
        ORANGE_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.ORANGE_SMOOTH_RESIN_BLOCK, ModBlocks.ORANGE_SMOOTH_RESIN_BLOCK);
        YELLOW_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.YELLOW_SMOOTH_RESIN_BLOCK, ModBlocks.YELLOW_SMOOTH_RESIN_BLOCK);
        LIME_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.LIME_SMOOTH_RESIN_BLOCK, ModBlocks.LIME_SMOOTH_RESIN_BLOCK);
        GREEN_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.GREEN_SMOOTH_RESIN_BLOCK, ModBlocks.GREEN_SMOOTH_RESIN_BLOCK);
        CYAN_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.CYAN_SMOOTH_RESIN_BLOCK, ModBlocks.CYAN_SMOOTH_RESIN_BLOCK);
        LIGHT_BLUE_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.LIGHT_BLUE_SMOOTH_RESIN_BLOCK, ModBlocks.LIGHT_BLUE_SMOOTH_RESIN_BLOCK);
        BLUE_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.BLUE_SMOOTH_RESIN_BLOCK, ModBlocks.BLUE_SMOOTH_RESIN_BLOCK);
        PURPLE_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.PURPLE_SMOOTH_RESIN_BLOCK, ModBlocks.PURPLE_SMOOTH_RESIN_BLOCK);
        MAGENTA_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.MAGENTA_SMOOTH_RESIN_BLOCK, ModBlocks.MAGENTA_SMOOTH_RESIN_BLOCK);
        PINK_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.PINK_SMOOTH_RESIN_BLOCK, ModBlocks.PINK_SMOOTH_RESIN_BLOCK);
        GOLDEN_SMOOTH_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK, ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK);

        WHITE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_SMOOTH_RESIN_BLOCK_LABELLED);
        LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED);
        GRAY_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.GRAY_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.GRAY_SMOOTH_RESIN_BLOCK_LABELLED);
        BLACK_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.BLACK_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.BLACK_SMOOTH_RESIN_BLOCK_LABELLED);
        BROWN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.BROWN_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.BROWN_SMOOTH_RESIN_BLOCK_LABELLED);
        RED_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.RED_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.RED_SMOOTH_RESIN_BLOCK_LABELLED);
        ORANGE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.ORANGE_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.ORANGE_SMOOTH_RESIN_BLOCK_LABELLED);
        YELLOW_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.YELLOW_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.YELLOW_SMOOTH_RESIN_BLOCK_LABELLED);
        LIME_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.LIME_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.LIME_SMOOTH_RESIN_BLOCK_LABELLED);
        GREEN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.GREEN_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.GREEN_SMOOTH_RESIN_BLOCK_LABELLED);
        CYAN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.CYAN_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.CYAN_SMOOTH_RESIN_BLOCK_LABELLED);
        LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED);
        BLUE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.BLUE_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.BLUE_SMOOTH_RESIN_BLOCK_LABELLED);
        PURPLE_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.PURPLE_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.PURPLE_SMOOTH_RESIN_BLOCK_LABELLED);
        MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED);
        PINK_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.PINK_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.PINK_SMOOTH_RESIN_BLOCK_LABELLED);
        GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED, ModBlocks.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED);

        WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK);
        WHITE_STRIPED_GRAY_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_GRAY_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_GRAY_RESIN_BLOCK);
        WHITE_STRIPED_BLACK_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_BLACK_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_BLACK_RESIN_BLOCK);
        WHITE_STRIPED_BROWN_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_BROWN_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_BROWN_RESIN_BLOCK);
        WHITE_STRIPED_RED_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_RED_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_RED_RESIN_BLOCK);
        WHITE_STRIPED_ORANGE_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_ORANGE_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_ORANGE_RESIN_BLOCK);
        WHITE_STRIPED_YELLOW_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_YELLOW_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_YELLOW_RESIN_BLOCK);
        WHITE_STRIPED_LIME_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_LIME_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_LIME_RESIN_BLOCK);
        WHITE_STRIPED_GREEN_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_GREEN_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_GREEN_RESIN_BLOCK);
        WHITE_STRIPED_CYAN_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_CYAN_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_CYAN_RESIN_BLOCK);
        WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK);
        WHITE_STRIPED_BLUE_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_BLUE_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_BLUE_RESIN_BLOCK);
        WHITE_STRIPED_PURPLE_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_PURPLE_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_PURPLE_RESIN_BLOCK);
        WHITE_STRIPED_MAGENTA_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_MAGENTA_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_MAGENTA_RESIN_BLOCK);
        WHITE_STRIPED_PINK_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_PINK_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_PINK_RESIN_BLOCK);
        WHITE_STRIPED_GOLDEN_RESIN_BLOCK = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK, ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK);

        WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED);
        WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED = registerBlockItem(ModBlockItemIds.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED, ModBlocks.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED);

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
            BLUE_SMOOTH_RESIN_BLOCK_LABELLED, PURPLE_SMOOTH_RESIN_BLOCK_LABELLED, MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED,PINK_SMOOTH_RESIN_BLOCK_LABELLED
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

        SMALL_TRIANGULAR_RACK = registerItem(ModItemIds.SMALL_TRIANGULAR_RACK, RackItem::new,
            new Properties().stacksTo(1)
                .component(ModDataComponents.RACK_CONTENTS, new RackContents(RackContentsUtils.TRIANGULAR_6))
        );
        MEDIUM_TRIANGULAR_RACK = registerItem(ModItemIds.MEDIUM_TRIANGULAR_RACK, RackItem::new,
            new Properties().stacksTo(1)
                .component(ModDataComponents.RACK_CONTENTS, new RackContents(RackContentsUtils.TRIANGULAR_10))
        );
        LARGE_TRIANGULAR_RACK = registerItem(ModItemIds.LARGE_TRIANGULAR_RACK, RackItem::new,
            new Properties().stacksTo(1)
                .component(ModDataComponents.RACK_CONTENTS, new RackContents(RackContentsUtils.TRIANGULAR_15))
        );
        DIAMOND_SHAPED_RACK = registerItem(ModItemIds.DIAMOND_SHAPED_RACK, RackItem::new,
            new Properties().stacksTo(1)
                .component(ModDataComponents.RACK_CONTENTS, new RackContents(RackContentsUtils.DIAMOND_9))
        );
    }

    public static void init() {

    }

    private static Item registerBlockItem(final BlockItemId blockItemId, final Block block) {
        return registerBlockItem(blockItemId, block, BlockItem::new);
    }

    private static Item registerBlockItem(final BlockItemId blockItemId, final Block block, final Item.Properties itemProperties) {
        return registerBlockItem(blockItemId, block, BlockItem::new, itemProperties);
    }

    private static Item registerBlockItem(final BlockItemId blockItemId, final Block block, final UnaryOperator<Item.Properties> propertiesFunction) {
        return registerBlockItem(blockItemId, block, (b, p) -> new BlockItem(block, propertiesFunction.apply(p)));
    }

    private static BlockItem registerBlockItem(final BlockItemId blockItemId, final Block block, final BiFunction<Block, Item.Properties, BlockItem> itemFactory) {
        return registerBlockItem(blockItemId, block, itemFactory, new Item.Properties());
    }

    private static BlockItem registerBlockItem(final BlockItemId blockItemId, final Block block, final BiFunction<Block, Item.Properties, BlockItem> itemFactory, final Item.Properties itemProperties) {
        final ResourceKey<Item> itemResourceKey = blockItemId.item();
        final BlockItem blockItem = itemFactory.apply(block, itemProperties.setId(itemResourceKey).useBlockDescriptionPrefix());
        blockItem.registerBlocks(Item.BY_BLOCK, blockItem);
        return Registry.register(BuiltInRegistries.ITEM, itemResourceKey, blockItem);
    }

    private static Item registerItem(final ResourceKey<Item> id, final Properties properties) {
        return registerItem(id, Item::new, properties);
    }

    private static Item registerItem(final ResourceKey<Item> id) {
        return registerItem(id, Item::new, new Properties());
    }

    private static Item registerItem(final ResourceKey<Item> id, final Function<Properties, Item> itemFactory) {
        return registerItem(id, itemFactory, new Properties());
    }

    private static Item registerItem(final ResourceKey<Item> id, final Function<Properties, Item> itemFactory, final Properties properties) {
        Item item = itemFactory.apply(properties.setId(id));
        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }
}
