package net.duppy_conqueror.resinbilliards.component;

import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.references.ModDataComponentTypeIds;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponentType.Builder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;

import java.util.function.UnaryOperator;

public class ModDataComponents {
    public static final DataComponentType<RackContents> RACK_CONTENTS = register(
        ModDataComponentTypeIds.RACK_CONTENTS,
        (Builder<RackContents> b) -> b.persistent(RackContents.CODEC).networkSynchronized(RackContents.STREAM_CODEC)
    );

    private static <T> DataComponentType<T> register(final ResourceKey<DataComponentType<?>> id, final UnaryOperator<Builder<T>> builder) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, builder.apply(DataComponentType.builder()).build());
    }
}
