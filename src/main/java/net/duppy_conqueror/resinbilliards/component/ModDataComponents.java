package net.duppy_conqueror.resinbilliards.component;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.references.ModDataComponentTypeIds;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponentType.Builder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.UnaryOperator;

public class ModDataComponents {
    public static final DeferredRegister.DataComponents DATA_COMPONENT_TYPES = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, ResinBilliards.MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<RackContents>> RACK_CONTENTS = register(
        ModDataComponentTypeIds.RACK_CONTENTS,
        (Builder<RackContents> builder) -> builder.persistent(RackContents.CODEC).networkSynchronized(RackContents.STREAM_CODEC)
    );

    public static void init(IEventBus modEventBus) {
        DATA_COMPONENT_TYPES.register(modEventBus);
    }

    private static <T> DeferredHolder<DataComponentType<?>, DataComponentType<T>> register(final ResourceKey<DataComponentType<?>> id, final UnaryOperator<Builder<T>> builder) {
        return DATA_COMPONENT_TYPES.registerComponentType(id.identifier().getPath(), builder);
    }
}
