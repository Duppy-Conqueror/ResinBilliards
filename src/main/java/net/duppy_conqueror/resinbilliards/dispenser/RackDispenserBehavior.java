package net.duppy_conqueror.resinbilliards.dispenser;

import net.duppy_conqueror.resinbilliards.component.ModDataComponents;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.utils.RackUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import org.jspecify.annotations.NonNull;

public class RackDispenserBehavior extends DefaultDispenseItemBehavior {
    public static RackDispenserBehavior INSTANCE = new RackDispenserBehavior();

    private RackDispenserBehavior() {

    }

    @Override
    protected @NonNull ItemStack execute(BlockSource source, @NonNull ItemStack dispensed) {
        final ServerLevel level = source.level();
        if (!level.isClientSide()) {
            final Direction dispenserFacing = source.state().getValue(DispenserBlock.FACING);
            final BlockPos dispenserPos = source.pos();
            final BlockPos frontPos = dispenserPos.relative(dispenserFacing);
            final RackContents contents = dispensed.get(ModDataComponents.RACK_CONTENTS);

            if (contents == null) {
                return dispensed;
            }

            // The spawning orientation depends on the dispenser's facing direction, similar to that of a player using a rack.
            // If the dispenser is facing up or down (e.g., vertically):
            //  - Get the strongest neighboring redstone signal value (NOT the value of the redstone signal that triggers the dispenser)
            //  - Modulo the value by 4, the orientation will be North for 0, East for 1, South for 2 and West for 3.
            // Otherwise, the orientation is the same as the dispenser's facing direction.
            final Direction useDirection;
            if (dispenserFacing.getAxis().isVertical()) {
                final int bestNeighborSignal = level.getBestNeighborSignal(dispenserPos);
                useDirection = switch (bestNeighborSignal % 4) {
                    case 1 -> Direction.EAST;
                    case 2 -> Direction.SOUTH;
                    case 3 -> Direction.WEST;
                    default -> Direction.NORTH;
                };
            } else {
                useDirection = dispenserFacing;
            }

            final boolean spawnResult = RackUtils.spawnSulfurCubes(level, frontPos, useDirection, contents, true, false);
            if (spawnResult) {
                dispensed.set(ModDataComponents.RACK_CONTENTS, contents.toEmptied());
            }
        }
        return dispensed;
    }
}
