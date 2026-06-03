package net.duppy_conqueror.resinbilliards.utils;

import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.PostSpawnProcessor;
import net.minecraft.world.entity.monster.cubemob.SulfurCube;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class RackUtils {
    public static boolean spawnSulfurCubes(
        final @NonNull ServerLevel level,
        final @NonNull BlockPos spawnCenterPos,
        final @NonNull Direction useDirection,
        final @NonNull RackContents contents,
        final boolean tryMoveDown,
        final boolean movedUp
    ) {
        // A list to keep track of spawned entities
        final List<Entity> spawned = new ArrayList<>();
        for (int i = 0; i < contents.size(); ++i) {
            final RackContents.Entry entry = contents.entries().get(i);
            final Vec3 placementOffset = contents.placementOffsets().get(i);
            final PostSpawnProcessor<SulfurCube> postSpawnProcessor = RackUtils.getPostSpawnProcessor(spawnCenterPos, useDirection, placementOffset, entry);
            final Entity maybeSpawned = EntityTypes.SULFUR_CUBE.spawn(level, postSpawnProcessor, spawnCenterPos, EntitySpawnReason.RESIN_BILLIARDS_RACK_ITEM_USE, tryMoveDown, movedUp);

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

    private static PostSpawnProcessor<SulfurCube> getPostSpawnProcessor(
        final @NonNull BlockPos spawnCenterPos,
        final @NonNull Direction useDirection,
        final @NonNull Vec3 placementOffset,
        final RackContents.@NonNull Entry entry
    ) {
        return (sulfurCube) -> {
            final Vec3 spawnPos = Vec3.atBottomCenterOf(spawnCenterPos)
                .relative(useDirection, placementOffset.x())
                .relative(useDirection.getClockWise(), placementOffset.z())
                .relative(Direction.UP, placementOffset.y());
            sulfurCube.setPos(spawnPos);
            sulfurCube.setYRot(useDirection.getOpposite().toYRot());
            if (entry.sulfurCubeContent().isPresent()) {
                sulfurCube.setComponent(DataComponents.SULFUR_CUBE_CONTENT, entry.sulfurCubeContent().get());
            }
            sulfurCube.setComponent(DataComponents.BUCKET_ENTITY_DATA, entry.bucketEntityData());
            if (entry.customName().isPresent()) {
                sulfurCube.setComponent(DataComponents.CUSTOM_NAME, entry.customName().get());
            }
        };
    }
}
