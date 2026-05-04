package net.duppy_conqueror.resinbilliards.references;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    public static final ResourceKey<Item> SMALL_TRIANGULAR_RACK = create("small_triangular_rack");
    public static final ResourceKey<Item> MEDIUM_TRIANGULAR_RACK = create("medium_triangular_rack");
    public static final ResourceKey<Item> LARGE_TRIANGULAR_RACK = create("large_triangular_rack");
    public static final ResourceKey<Item> DIAMOND_SHAPED_RACK = create("diamond_shaped_rack");

    private static ResourceKey<Item> create(final String itemName) {
        final Identifier itemId = Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, itemName);
        return ResourceKey.create(Registries.ITEM, itemId);
    }
}
