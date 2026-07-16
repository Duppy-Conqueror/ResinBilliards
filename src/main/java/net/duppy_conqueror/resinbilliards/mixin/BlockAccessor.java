package net.duppy_conqueror.resinbilliards.mixin;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Block.class)
public interface BlockAccessor {
    @Invoker("registerDefaultState")
    void resinbilliards$registerDefaultState(BlockState state);
}
