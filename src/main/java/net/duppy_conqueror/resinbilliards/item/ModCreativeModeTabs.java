package net.duppy_conqueror.resinbilliards.item;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.block.ModBlocks;
import net.duppy_conqueror.resinbilliards.utils.ColorUtils;
import net.duppy_conqueror.resinbilliards.utils.FunctionUtils;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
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
            .icon(() -> new ItemStack(ModBlocks.WHITE_SMOOTH_RESIN_BLOCK))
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
    }

    public static void init() {

    }

    private static ResourceKey<CreativeModeTab> createKey(final String id) {
        return ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, id));
    }
}
