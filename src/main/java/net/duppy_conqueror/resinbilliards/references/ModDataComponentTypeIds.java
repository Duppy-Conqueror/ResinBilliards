package net.duppy_conqueror.resinbilliards.references;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

public class ModDataComponentTypeIds {
    public static final ResourceKey<DataComponentType<?>> RACK_CONTENTS = create("rack_contents");

    private static ResourceKey<DataComponentType<?>> create(final String name) {
        final Identifier dataComponentId = Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, name);
        return ResourceKey.create(Registries.DATA_COMPONENT_TYPE, dataComponentId);
    }
}
