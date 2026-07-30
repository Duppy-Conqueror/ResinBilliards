package net.duppy_conqueror.resinbilliards.tags;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> RACKS = create("racks");

    public static final TagKey<Item> SULFUR_CUBE_ARCHETYPE_FAST_FLAT_REGULAR_FRICTION = create("sulfur_cube_archetype/fast_flat_regular_friction");
    public static final TagKey<Item> SULFUR_CUBE_ARCHETYPE_FAST_FLAT_EXTRA_SLIDING = create("sulfur_cube_archetype/fast_flat_extra_sliding");

    private static TagKey<Item> create(final String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, name));
    }
}
