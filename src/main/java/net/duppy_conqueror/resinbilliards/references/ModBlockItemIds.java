package net.duppy_conqueror.resinbilliards.references;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.ColorCollection;

public class ModBlockItemIds {
    // Smooth Resin Block
    public static final BlockItemId SMOOTH_RESIN_BLOCK = create("smooth_resin_block");

    // Stained Smooth Resin Blocks
    public static final BlockItemId WHITE_SMOOTH_RESIN_BLOCK = create("white_smooth_resin_block");
    public static final BlockItemId LIGHT_GRAY_SMOOTH_RESIN_BLOCK = create("light_gray_smooth_resin_block");
    public static final BlockItemId GRAY_SMOOTH_RESIN_BLOCK = create("gray_smooth_resin_block");
    public static final BlockItemId BLACK_SMOOTH_RESIN_BLOCK = create("black_smooth_resin_block");
    public static final BlockItemId BROWN_SMOOTH_RESIN_BLOCK = create("brown_smooth_resin_block");
    public static final BlockItemId RED_SMOOTH_RESIN_BLOCK = create("red_smooth_resin_block");
    public static final BlockItemId ORANGE_SMOOTH_RESIN_BLOCK = create("orange_smooth_resin_block");
    public static final BlockItemId YELLOW_SMOOTH_RESIN_BLOCK = create("yellow_smooth_resin_block");
    public static final BlockItemId LIME_SMOOTH_RESIN_BLOCK = create("lime_smooth_resin_block");
    public static final BlockItemId GREEN_SMOOTH_RESIN_BLOCK = create("green_smooth_resin_block");
    public static final BlockItemId CYAN_SMOOTH_RESIN_BLOCK = create("cyan_smooth_resin_block");
    public static final BlockItemId LIGHT_BLUE_SMOOTH_RESIN_BLOCK = create("light_blue_smooth_resin_block");
    public static final BlockItemId BLUE_SMOOTH_RESIN_BLOCK = create("blue_smooth_resin_block");
    public static final BlockItemId PURPLE_SMOOTH_RESIN_BLOCK = create("purple_smooth_resin_block");
    public static final BlockItemId MAGENTA_SMOOTH_RESIN_BLOCK = create("magenta_smooth_resin_block");
    public static final BlockItemId PINK_SMOOTH_RESIN_BLOCK = create("pink_smooth_resin_block");
    public static final BlockItemId GOLDEN_SMOOTH_RESIN_BLOCK = create("golden_smooth_resin_block");

    // Stained Smooth Resin Blocks, Labelled
    public static final BlockItemId WHITE_SMOOTH_RESIN_BLOCK_LABELLED = create("white_smooth_resin_block_labelled");
    public static final BlockItemId LIGHT_GRAY_SMOOTH_RESIN_BLOCK_LABELLED = create("light_gray_smooth_resin_block_labelled");
    public static final BlockItemId GRAY_SMOOTH_RESIN_BLOCK_LABELLED = create("gray_smooth_resin_block_labelled");
    public static final BlockItemId BLACK_SMOOTH_RESIN_BLOCK_LABELLED = create("black_smooth_resin_block_labelled");
    public static final BlockItemId BROWN_SMOOTH_RESIN_BLOCK_LABELLED = create("brown_smooth_resin_block_labelled");
    public static final BlockItemId RED_SMOOTH_RESIN_BLOCK_LABELLED = create("red_smooth_resin_block_labelled");
    public static final BlockItemId ORANGE_SMOOTH_RESIN_BLOCK_LABELLED = create("orange_smooth_resin_block_labelled");
    public static final BlockItemId YELLOW_SMOOTH_RESIN_BLOCK_LABELLED = create("yellow_smooth_resin_block_labelled");
    public static final BlockItemId LIME_SMOOTH_RESIN_BLOCK_LABELLED = create("lime_smooth_resin_block_labelled");
    public static final BlockItemId GREEN_SMOOTH_RESIN_BLOCK_LABELLED = create("green_smooth_resin_block_labelled");
    public static final BlockItemId CYAN_SMOOTH_RESIN_BLOCK_LABELLED = create("cyan_smooth_resin_block_labelled");
    public static final BlockItemId LIGHT_BLUE_SMOOTH_RESIN_BLOCK_LABELLED = create("light_blue_smooth_resin_block_labelled");
    public static final BlockItemId BLUE_SMOOTH_RESIN_BLOCK_LABELLED = create("blue_smooth_resin_block_labelled");
    public static final BlockItemId PURPLE_SMOOTH_RESIN_BLOCK_LABELLED = create("purple_smooth_resin_block_labelled");
    public static final BlockItemId MAGENTA_SMOOTH_RESIN_BLOCK_LABELLED = create("magenta_smooth_resin_block_labelled");
    public static final BlockItemId PINK_SMOOTH_RESIN_BLOCK_LABELLED = create("pink_smooth_resin_block_labelled");
    public static final BlockItemId GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED = create("gold_smooth_resin_block_labelled");

    // White-striped Resin Blocks
    public static final BlockItemId WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK = create("white_striped_light_gray_resin_block");
    public static final BlockItemId WHITE_STRIPPED_GRAY_RESIN_BLOCK = create("white_striped_gray_resin_block");
    public static final BlockItemId WHITE_STRIPED_BLACK_RESIN_BLOCK = create("white_striped_black_resin_block");
    public static final BlockItemId WHITE_STRIPED_BROWN_RESIN_BLOCK = create("white_striped_brown_resin_block");
    public static final BlockItemId WHITE_STRIPED_RED_RESIN_BLOCK = create("white_striped_red_resin_block");
    public static final BlockItemId WHITE_STRIPED_ORANGE_RESIN_BLOCK = create("white_striped_orange_resin_block");
    public static final BlockItemId WHITE_STRIPED_YELLOW_RESIN_BLOCK = create("white_striped_yellow_resin_block");
    public static final BlockItemId WHITE_STRIPED_LIME_RESIN_BLOCK = create("white_striped_lime_resin_block");
    public static final BlockItemId WHITE_STRIPED_GREEN_RESIN_BLOCK = create("white_striped_green_resin_block");
    public static final BlockItemId WHITE_STRIPED_CYAN_RESIN_BLOCK = create("white_striped_cyan_resin_block");
    public static final BlockItemId WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK = create("white_striped_light_blue_resin_block");
    public static final BlockItemId WHITE_STRIPED_BLUE_RESIN_BLOCK = create("white_striped_blue_resin_block");
    public static final BlockItemId WHITE_STRIPED_PURPLE_RESIN_BLOCK = create("white_striped_purple_resin_block");
    public static final BlockItemId WHITE_STRIPED_MAGENTA_RESIN_BLOCK = create("white_striped_magenta_resin_block");
    public static final BlockItemId WHITE_STRIPED_PINK_RESIN_BLOCK = create("white_striped_pink_resin_block");
    public static final BlockItemId WHITE_STRIPED_GOLDEN_RESIN_BLOCK = create("white_striped_golden_resin_block");

    // White-striped Resin Blocks, Labelled
    public static final BlockItemId WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK_LABELLED = create("white_striped_light_gray_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_GRAY_RESIN_BLOCK_LABELLED = create("white_striped_gray_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_BLACK_RESIN_BLOCK_LABELLED = create("white_striped_black_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED = create("white_striped_brown_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED = create("white_striped_red_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED = create("white_striped_orange_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED = create("white_striped_yellow_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_LIME_RESIN_BLOCK_LABELLED = create("white_striped_lime_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED = create("white_striped_green_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_CYAN_RESIN_BLOCK_LABELLED = create("white_striped_cyan_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_LIGHT_BLUE_RESIN_BLOCK_LABELLED = create("white_striped_light_blue_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED = create("white_striped_blue_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED = create("white_striped_purple_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_MAGENTA_RESIN_BLOCK_LABELLED = create("white_striped_magenta_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_PINK_RESIN_BLOCK_LABELLED = create("white_striped_pink_resin_block_labelled");
    public static final BlockItemId WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED = create("white_striped_golden_resin_block_labelled");

    public static final ColorCollection<BlockItemId> STAINED_SMOOTH_RESIN_BLOCKS;
    public static final ColorCollection<BlockItemId> STAINED_SMOOTH_RESIN_BLOCKS_LABELLED;

    public static final ColorCollection<BlockItemId> WHITE_STRIPED_RESIN_BLOCKS;
    public static final ColorCollection<BlockItemId> WHITE_STRIPED_RESIN_BLOCKS_LABELLED;

    static {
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
            null, WHITE_STRIPED_LIGHT_GRAY_RESIN_BLOCK, WHITE_STRIPPED_GRAY_RESIN_BLOCK, WHITE_STRIPED_BLACK_RESIN_BLOCK,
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

    private static BlockItemId create(String name) {
        return create(name, name);
    }

    private static BlockItemId create(final String blockName, final String itemName) {
        final Identifier blockId = Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, blockName);
        final Identifier itemId = Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, itemName);
        return new BlockItemId(ResourceKey.create(Registries.BLOCK, blockId), ResourceKey.create(Registries.ITEM, itemId));
    }
}
