package net.duppy_conqueror.resinbilliards.utils;

import net.duppy_conqueror.resinbilliards.block.SimpleDirectionalBlock;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;

import java.util.function.Function;

import static net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class BlockUtils {
    public static Function<Properties, Block> rotatedPillarBlockFactory(final Axis defaultAxis) {
        if (defaultAxis == null) {
            return RotatedPillarBlock::new;
        }
        return (properties) -> {
            final Block ret = new RotatedPillarBlock(properties);
            ret.registerDefaultState(ret.defaultBlockState().setValue(RotatedPillarBlock.AXIS, defaultAxis));
            return ret;
        };
    }

    public static Function<Properties, Block> simpleDirectionalBlockFactory(final Direction defaultFacing) {
        return defaultFacing == null ? SimpleDirectionalBlock::new : ((properties) -> new SimpleDirectionalBlock(properties, defaultFacing));
    }
}
