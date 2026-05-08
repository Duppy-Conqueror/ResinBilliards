package net.duppy_conqueror.resinbilliards.dispenser;

import net.duppy_conqueror.resinbilliards.component.ModDataComponents;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.cubemob.SulfurCube;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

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
            final Direction spawnFacing;
            if (dispenserFacing.getAxis().isVertical()) {
                final int bestNeighborSignal = level.getBestNeighborSignal(dispenserPos);
                spawnFacing = switch (bestNeighborSignal % 4) {
                    case 1 -> Direction.EAST;
                    case 2 -> Direction.SOUTH;
                    case 3 -> Direction.WEST;
                    default -> Direction.NORTH;
                };
            } else {
                spawnFacing = dispenserFacing;
            }

            final boolean spawnResult = spawnMobs(level, contents, frontPos, spawnFacing);
            if (spawnResult) {
                dispensed.set(ModDataComponents.RACK_CONTENTS, contents.toEmptied());
            }
        }
        return dispensed;
    }

    private static boolean spawnMobs(
        final ServerLevel level,
        final RackContents contents,
        final BlockPos spawnCenterPos,
        final Direction facing
    ) {
        if (contents == null) {
            return false;
        }

        // A list to keep track of spawned entities
        final List<Entity> spawned = new ArrayList<>();
        for (int i = 0; i < contents.size(); ++i) {
            final RackContents.Entry entry = contents.entries().get(i);
            final Vec3 placementOffset = contents.placementOffsets().get(i);
            final Consumer<SulfurCube> postSpawnConfig = (sulfurCube) -> {
                final Vec3 spawnPos = Vec3.atBottomCenterOf(spawnCenterPos)
                    .relative(facing, placementOffset.x())
                    .relative(facing.getClockWise(), placementOffset.z())
                    .relative(Direction.UP, placementOffset.y());
                sulfurCube.setPos(spawnPos);
                sulfurCube.setYRot(facing.getOpposite().toYRot());
                if (entry.sulfurCubeContent().isPresent()) {
                    sulfurCube.setComponent(DataComponents.SULFUR_CUBE_CONTENT, entry.sulfurCubeContent().get());
                }
                sulfurCube.setComponent(DataComponents.BUCKET_ENTITY_DATA, entry.bucketEntityData());
                if (entry.customName().isPresent()) {
                    sulfurCube.setComponent(DataComponents.CUSTOM_NAME, entry.customName().get());
                }
            };
            final Entity maybeSpawned = EntityTypes.SULFUR_CUBE.spawn(
                level,
                postSpawnConfig,
                spawnCenterPos,
                EntitySpawnReason.RESIN_BILLIARDS_RACK_ITEM_USE,
                true,
                false
            );
            if (maybeSpawned != null) {
                spawned.add(maybeSpawned);
            } else {
                break;
            }
        }

        // If not all entities are spawned, discard the spawned entities and mark as fail
        // Otherwise, empty the rack content
        if (spawned.size() != contents.size()) {
            spawned.forEach(Entity::discard);
            return false;
        } else {
            return true;
        }
    }
}
