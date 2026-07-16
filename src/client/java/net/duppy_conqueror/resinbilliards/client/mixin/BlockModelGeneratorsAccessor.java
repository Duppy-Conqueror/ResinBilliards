package net.duppy_conqueror.resinbilliards.client.mixin;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(BlockModelGenerators.class)
public interface BlockModelGeneratorsAccessor {
    @Accessor("ROTATION_FACING")
    static PropertyDispatch<VariantMutator> ROTATION_FACING() {
        throw new AssertionError();
    }

    @Invoker("createRotatedPillar")
    static PropertyDispatch<VariantMutator> createRotatedPillar() {
        throw new AssertionError();
    }
}
