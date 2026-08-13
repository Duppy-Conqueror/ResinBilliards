package net.duppy_conqueror.resinbilliards.item;

import net.duppy_conqueror.resinbilliards.component.ModDataComponents;
import net.duppy_conqueror.resinbilliards.inventory.tooltip.RackToolTip;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.item.component.RackContents.Mutable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.cubemob.SulfurCube;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RackItem extends Item {
    private static final int FULL_BAR_COLOR = ARGB.colorFromFloat(1.0F, 1.0F, 0.33F, 0.33F);
    private static final int BAR_COLOR = ARGB.colorFromFloat(1.0F, 0.44F, 0.53F, 1.0F);

    public RackItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        final Level level = context.getLevel();
        // Check if level is ServerLevel
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        } else {
            final BlockPos pos = context.getClickedPos();
            final BlockState blockState = level.getBlockState(pos);
            final Direction clickedFace = context.getClickedFace();
            final Direction userFacing = context.getHorizontalDirection();
            final ItemStack itemStack = context.getItemInHand();
            final Player player = context.getPlayer();

            // Check if the clicked face is of y-axis
            if (clickedFace.getAxis() != Direction.Axis.Y) {
                return InteractionResult.PASS;
            }

            // If the block does not have collision, set the spawn position to be the block position itself.
            // Otherwise, set the spawn position below or above the block depending on the clicked face.
            final BlockPos spawnCenterPos = blockState.getCollisionShape(level, pos).isEmpty() ? pos : pos.relative(clickedFace);
            final boolean movedUp = !pos.equals(spawnCenterPos) && clickedFace == Direction.UP;

            final RackContents rackContents = itemStack.get(ModDataComponents.RACK_CONTENTS);
            if (rackContents == null) {
                return InteractionResult.PASS;
            }

            // Attempt to spawn mobs stored inside the rack
            final boolean spawned = spawnSulfurCubes(serverLevel, spawnCenterPos, userFacing, rackContents, true, movedUp);
            if (spawned && player != null) {
                player.awardStat(Stats.ITEM_USED.get(this));
                if (!player.hasInfiniteMaterials()) {
                    itemStack.set(ModDataComponents.RACK_CONTENTS, rackContents.toEmptied());
                }
            }
            return spawned ? InteractionResult.SUCCESS : InteractionResult.FAIL;
        }
    }

    @Override
    public boolean overrideOtherStackedOnMe(
        final ItemStack self, final @NonNull ItemStack other, final @NonNull Slot slot, final @NonNull ClickAction clickAction, final @NonNull Player player, final @NonNull SlotAccess carriedItem
    ) {
        final RackContents initialContents = self.get(ModDataComponents.RACK_CONTENTS);
        if (initialContents == null) {
            return false;
        } else {
            final Mutable contents = new Mutable(initialContents);
            if (clickAction == ClickAction.SECONDARY) {
                if (other.is(Items.BUCKET)) {
                    if (slot.allowModification(player)) {
                        final ItemStack extracted = contents.extractOne(new ItemStack(Items.SULFUR_CUBE_BUCKET));
                        if (extracted != null) {
                            carriedItem.get().shrink(1);
                            if (carriedItem.get().isEmpty()) {
                                carriedItem.set(extracted);
                            } else {
                                player.getInventory().add(extracted);
                            }
                            playExtractSound(player);
                        }
                    }
                    self.set(ModDataComponents.RACK_CONTENTS, contents.toImmutable());
                    return true;
                } else if (other.is(Items.SULFUR_CUBE_BUCKET)) {
                    boolean insertResult = false;
                    if (slot.allowModification(player)) {
                        if (contents.hasEntrySelected()) {
                            insertResult = contents.trySwap(other);
                        } else if (contents.tryInsert(other)) {
                            carriedItem.set(Items.BUCKET.getDefaultInstance());
                            insertResult = true;
                        }
                    }

                    if (insertResult) {
                        playInsertSound(player);
                    } else {
                        playInsertFailSound(player);
                    }

                    self.set(ModDataComponents.RACK_CONTENTS, contents.toImmutable());
                    return true;
                }
            }
            return false;
        }
    }

    @Override
    public boolean isBarVisible(ItemStack self) {
        final RackContents contents = self.getOrDefault(ModDataComponents.RACK_CONTENTS, RackContents.EMPTY);
        return !contents.isEmpty();
    }

    @Override
    public int getBarWidth(ItemStack self) {
        final RackContents contents = self.getOrDefault(ModDataComponents.RACK_CONTENTS, RackContents.EMPTY);
        return Mth.clamp(Math.round(contents.size() * 13.0F / contents.capacity()), 0, 13);
    }

    @Override
    public int getBarColor(ItemStack self) {
        final RackContents contents = self.getOrDefault(ModDataComponents.RACK_CONTENTS, RackContents.EMPTY);
        return contents.isFull() ? FULL_BAR_COLOR : BAR_COLOR;
    }

    public static void toggleSelectedIndex(final ItemStack stack, final int selectedEntryIndex) {
        RackContents initialContents = stack.get(ModDataComponents.RACK_CONTENTS);
        if (initialContents != null) {
            Mutable mutableContents = new Mutable(initialContents);
            mutableContents.toggleSelectedItem(selectedEntryIndex);
            stack.set(ModDataComponents.RACK_CONTENTS, mutableContents.toImmutable());
        }
    }

    public static int getSelectedEntryIndex(final ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.RACK_CONTENTS, RackContents.EMPTY).getSelectedEntryIndex();
    }

    public static int getNumberOfEntriesToShow(final ItemStack stack) {
        RackContents contents = stack.getOrDefault(ModDataComponents.RACK_CONTENTS, RackContents.EMPTY);
        return contents.getNumberOfEntriesToShow();
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack rack) {
        final TooltipDisplay display = rack.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
        return !display.shows(ModDataComponents.RACK_CONTENTS.get()) ?
            Optional.empty() :
            Optional.ofNullable(rack.get(ModDataComponents.RACK_CONTENTS)).map(RackToolTip::new);
    }

    @Override
    public void onDestroyed(final ItemEntity itemEntity) {
        final RackContents contents = itemEntity.getItem().get(ModDataComponents.RACK_CONTENTS);
        if (contents != null) {
            itemEntity.getItem().set(ModDataComponents.RACK_CONTENTS, contents.toEmptied());
            final Level level = itemEntity.level();
            if (level instanceof ServerLevel serverLevel) {
                spawnSulfurCubes(serverLevel, itemEntity.getOnPos(), itemEntity.getDirection(), contents, true, false);
            }
        }
    }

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
            final PostSpawnProcessor<SulfurCube> postSpawnProcessor = getPostSpawnProcessor(spawnCenterPos, useDirection, placementOffset, entry);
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

    private static void playInsertSound(final Entity entity) {
        entity.playSound(SoundEvents.BUCKET_EMPTY_SULFUR_CUBE, 1.0F, 1.0F);
        entity.playSound(SoundEvents.BUNDLE_INSERT, 1.0F, 1.0F);
    }

    private static void playInsertFailSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
    }

    private static void playExtractSound(final Entity entity) {
        entity.playSound(SoundEvents.BUCKET_FILL_SULFUR_CUBE, 1.0F, 1.0F);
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
