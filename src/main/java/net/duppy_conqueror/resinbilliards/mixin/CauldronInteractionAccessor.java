package net.duppy_conqueror.resinbilliards.mixin;

import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(CauldronInteraction.class)
public interface CauldronInteractionAccessor {
    @Mixin(CauldronInteraction.Dispatcher.class)
    interface DispatcherAccessor {
        @Invoker("put")
        void resinbilliards$put(final Item item, final CauldronInteraction interaction);

        @Invoker("put")
        void resinbilliards$put(final TagKey<Item> tag, final CauldronInteraction interaction);
    }
}
