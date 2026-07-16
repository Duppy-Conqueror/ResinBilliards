package net.duppy_conqueror.resinbilliards.utils;

import net.duppy_conqueror.resinbilliards.block.SimpleDirectionalBlock;
import net.duppy_conqueror.resinbilliards.mixin.BlockAccessor;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

import static net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class BlockUtils {
    public static Function<Properties, Block> rotatedPillarBlockFactory(final @Nullable Axis defaultAxis) {
        if (defaultAxis == null) {
            return RotatedPillarBlock::new;
        }
        return (properties) -> {
            final Block ret = new RotatedPillarBlock(properties);
            ((BlockAccessor) ret).resinbilliards$registerDefaultState(ret.defaultBlockState().setValue(RotatedPillarBlock.AXIS, defaultAxis));
            return ret;
        };
    }

    public static Function<Properties, Block> simpleDirectionalBlockFactory(final Direction defaultFacing) {
        return defaultFacing == null ? SimpleDirectionalBlock::new : ((properties) -> new SimpleDirectionalBlock(properties, defaultFacing));
    }
}
