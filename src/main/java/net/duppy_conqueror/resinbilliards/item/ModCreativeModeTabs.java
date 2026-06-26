package net.duppy_conqueror.resinbilliards.item;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.component.ModDataComponents;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;
import net.duppy_conqueror.resinbilliards.utils.FunctionUtils;
import net.duppy_conqueror.resinbilliards.utils.RackContentsUtils;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import static net.minecraft.world.item.CreativeModeTab.ItemDisplayParameters;
import static net.minecraft.world.item.CreativeModeTab.Output;


public class ModCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> RESIN_BILLIARDS;

    public static final CreativeModeTab RESIN_BILLIARDS_TAB;

    static {
        RESIN_BILLIARDS = createKey(ResinBilliards.MOD_ID);

        RESIN_BILLIARDS_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("itemGroup.resinbilliards"))
            .icon(() -> new ItemStack(ModBlocks.BLACK_SMOOTH_RESIN_BLOCK_LABELLED))
            .displayItems(ModCreativeModeTabs::addItems)
            .build();

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, RESIN_BILLIARDS, RESIN_BILLIARDS_TAB);
    }

    private static void addItems(ItemDisplayParameters parameters, Output output) {
        output.accept(ModItems.SMOOTH_RESIN_BLOCK);

        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach((dyeColor -> output.accept(ModItems.STAINED_SMOOTH_RESIN_BLOCKS.pick(dyeColor))));
        output.accept(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK);

        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach((dyeColor -> output.accept(ModItems.STAINED_SMOOTH_RESIN_BLOCKS_LABELLED.pick(dyeColor))));
        output.accept(ModItems.GOLDEN_SMOOTH_RESIN_BLOCK_LABELLED);

        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(FunctionUtils.consumeNonNullOnly(output::accept, ModItems.WHITE_STRIPED_RESIN_BLOCKS::pick));
        output.accept(ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK);

        ColorUtils.GAMEPLAY_COLOR_ORDER.forEach(FunctionUtils.consumeNonNullOnly(output::accept, ModItems.WHITE_STRIPED_RESIN_BLOCKS_LABELLED::pick));
        output.accept(ModItems.WHITE_STRIPED_GOLDEN_RESIN_BLOCK_LABELLED);

        output.accept(ModItems.SMALL_TRIANGULAR_RACK);
        output.accept(ModItems.MEDIUM_TRIANGULAR_RACK);
        output.accept(ModItems.LARGE_TRIANGULAR_RACK);
        output.accept(ModItems.DIAMOND_SHAPED_RACK);

        final ItemStack snookerSixRedsRack = new ItemStack(ModItems.SMALL_TRIANGULAR_RACK);
        snookerSixRedsRack.set(ModDataComponents.RACK_CONTENTS, RackContentsUtils.snookerSixReds(ModItems.RED_SMOOTH_RESIN_BLOCK));
        snookerSixRedsRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.snooker_six_red_rack"));
        output.accept(snookerSixRedsRack);

        final ItemStack snookerTenRedsRack = new ItemStack(ModItems.MEDIUM_TRIANGULAR_RACK);
        snookerTenRedsRack.set(ModDataComponents.RACK_CONTENTS, RackContentsUtils.snookerTenReds(ModItems.RED_SMOOTH_RESIN_BLOCK));
        snookerTenRedsRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.snooker_ten_red_rack"));
        output.accept(snookerTenRedsRack);

        final ItemStack snookerFifteenRedsRack = new ItemStack(ModItems.LARGE_TRIANGULAR_RACK);
        snookerFifteenRedsRack.set(ModDataComponents.RACK_CONTENTS, RackContentsUtils.snookerFifteenReds(ModItems.RED_SMOOTH_RESIN_BLOCK));
        snookerFifteenRedsRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.snooker_fifteen_red_rack"));
        output.accept(snookerFifteenRedsRack);

        final ItemStack englishEightPoolRack = new ItemStack(ModItems.LARGE_TRIANGULAR_RACK);
        englishEightPoolRack.set(ModDataComponents.RACK_CONTENTS,
            RackContentsUtils.englishEightBallPool(ModItems.RED_SMOOTH_RESIN_BLOCK, ModItems.YELLOW_SMOOTH_RESIN_BLOCK, ModItems.BLACK_SMOOTH_RESIN_BLOCK_LABELLED)
        );
        englishEightPoolRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.english_eight_ball_pool_rack"));
        output.accept(englishEightPoolRack);

        final ItemStack americanEightBallPoolRack = new ItemStack(ModItems.LARGE_TRIANGULAR_RACK);
        americanEightBallPoolRack.set(ModDataComponents.RACK_CONTENTS, RackContentsUtils.americanEightBallPool(
            ModItems.YELLOW_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BLUE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.RED_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.PURPLE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.ORANGE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.GREEN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BROWN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BLACK_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_RED_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_PURPLE_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_ORANGE_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_GREEN_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_BROWN_RESIN_BLOCK_LABELLED
        ));
        americanEightBallPoolRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.american_eight_ball_pool_rack"));
        output.accept(americanEightBallPoolRack);


        final ItemStack nineBallPoolRack = new ItemStack(ModItems.DIAMOND_SHAPED_RACK);
        nineBallPoolRack.set(ModDataComponents.RACK_CONTENTS, RackContentsUtils.nineBallPool(
            ModItems.YELLOW_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BLUE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.RED_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.PURPLE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.ORANGE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.GREEN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BROWN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BLACK_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED
        ));
        nineBallPoolRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.nine_ball_pool_rack"));
        output.accept(nineBallPoolRack);

        final ItemStack tenBallPoolRack = new ItemStack(ModItems.MEDIUM_TRIANGULAR_RACK);
        tenBallPoolRack.set(ModDataComponents.RACK_CONTENTS, RackContentsUtils.tenBallPool(
            ModItems.YELLOW_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BLUE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.RED_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.PURPLE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.ORANGE_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.GREEN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BROWN_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.BLACK_SMOOTH_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_YELLOW_RESIN_BLOCK_LABELLED,
            ModItems.WHITE_STRIPED_BLUE_RESIN_BLOCK_LABELLED
        ));
        tenBallPoolRack.set(DataComponents.CUSTOM_NAME, Component.translatable("item.resinbilliards.special.ten_ball_pool_rack"));
        output.accept(tenBallPoolRack);
    }

    public static void init() {

    }

    private static ResourceKey<CreativeModeTab> createKey(final String id) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, id));
    }
}
