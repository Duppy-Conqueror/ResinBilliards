package net.duppy_conqueror.resinbilliards.item.component;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.duppy_conqueror.resinbilliards.utils.RackContentsUtils;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.SulfurCubeContent;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.*;

public class RackContents implements TooltipComponent {
    public static final RackContents EMPTY = new RackContents(List.of());

    public static Codec<RackContents> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        Vec3.CODEC.listOf().fieldOf("placement_offsets").forGetter(RackContents::placementOffsets),
        Entry.CODEC.listOf().fieldOf("entries").forGetter(RackContents::entries)
    ).apply(instance, RackContents::new));

    public static StreamCodec<ByteBuf, RackContents> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

    private final List<Vec3> placementOffsets;
    private final List<Entry> entries;

    private final int selectedEntryIndex;

    public RackContents(final @NonNull List<Vec3> placementOffsets, final @NonNull List<Entry> entries, final int selectedEntryIndex) {
        if (placementOffsets.size() < entries.size()) {
            throw new IllegalArgumentException("Size of 'placement_offsets' must be equal or greater than size of 'entries'");
        }

        if (placementOffsets.equals(RackContentsUtils.TRIANGULAR_6)) {
            this.placementOffsets = RackContentsUtils.TRIANGULAR_6;
        } else if (placementOffsets.equals(RackContentsUtils.TRIANGULAR_10)) {
            this.placementOffsets = RackContentsUtils.TRIANGULAR_10;
        } else if (placementOffsets.equals(RackContentsUtils.TRIANGULAR_15)) {
            this.placementOffsets = RackContentsUtils.TRIANGULAR_15;
        } else if (placementOffsets.equals(RackContentsUtils.DIAMOND_9)) {
            this.placementOffsets = RackContentsUtils.DIAMOND_9;
        } else {
            this.placementOffsets = placementOffsets;
        }

        this.entries = entries;
        this.selectedEntryIndex = selectedEntryIndex;
    }

    public RackContents(final @NonNull List<Vec3> placementOffsets, final @NonNull List<Entry> entries) {
        this(placementOffsets, entries, -1);
    }

    public RackContents(final @NonNull List<Vec3> placementOffsets) {
        this(placementOffsets, List.of(), -1);
    }

    public List<Vec3> placementOffsets() {
        return this.placementOffsets;
    }

    public List<Entry> entries() {
        return this.entries;
    }

    public boolean isEmpty() {
        return this.entries.isEmpty();
    }

    public boolean isFull() {
        return this.size() == this.capacity();
    }

    public int size() {
        return this.entries.size();
    }

    public int capacity() {
        return this.placementOffsets.size();
    }

    public int getNumberOfEntriesToShow() {
        if (this.placementOffsets == RackContentsUtils.TRIANGULAR_6
            || this.placementOffsets == RackContentsUtils.TRIANGULAR_10
            || this.placementOffsets == RackContentsUtils.TRIANGULAR_15
            || this.placementOffsets == RackContentsUtils.DIAMOND_9) {
            return this.capacity();
        } else {
            int numberOfItemStacks = this.size();
            int availableItemsToShow = numberOfItemStacks > 12 ? 11 : 12;
            int itemsOnNonFullRow = numberOfItemStacks % 4;
            int emptySpaceOnNonFullRow = itemsOnNonFullRow == 0 ? 0 : 4 - itemsOnNonFullRow;
            return Math.min(numberOfItemStacks, availableItemsToShow - emptySpaceOnNonFullRow);
        }
    }

    public int getSelectedEntryIndex() {
        return this.selectedEntryIndex;
    }

    public RackContents.@Nullable Entry getSelectedEntry() {
        return this.selectedEntryIndex == -1 ? null : this.entries.get(this.selectedEntryIndex); // TODO: Temp impl, needs correction
    }

    public RackContents toEmptied() {
        return new RackContents(this.placementOffsets);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        } else {
            return (obj instanceof RackContents contents)
                && this.placementOffsets.equals(contents.placementOffsets)
                && this.entries.equals(contents.entries);
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.placementOffsets, this.entries);
    }

    @Override
    public String toString() {
        return "RackContents" + this.placementOffsets + this.entries;
    }

    public record Entry(
        Optional<SulfurCubeContent> sulfurCubeContent,
        CustomData bucketEntityData,
        Optional<Component> customName
    ) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.optionalField("sulfur_cube_content", SulfurCubeContent.CODEC, true).forGetter(Entry::sulfurCubeContent),
            CustomData.CODEC.fieldOf("bucket_entity_data").forGetter(Entry::bucketEntityData),
            Codec.optionalField("custom_name", ComponentSerialization.CODEC, true).forGetter(Entry::customName)
        ).apply(instance, Entry::new));
    }

    public static class Mutable {
        private final List<Vec3> placementOffsets;
        private final List<Entry> entries;

        private int selectedEntryIndex;

        public Mutable(final @NonNull RackContents contents) {
            this.placementOffsets = contents.placementOffsets;
            this.entries = new ArrayList<>(contents.entries);
            this.selectedEntryIndex = contents.selectedEntryIndex;
        }

        public Mutable clearEntities() {
            this.entries.clear();
            this.selectedEntryIndex = -1;
            return this;
        }

        public boolean isEmpty() {
            return this.entries.isEmpty();
        }

        public boolean isFull() {
            return this.size() == this.capacity();
        }

        public int size() {
            return this.entries.size();
        }

        public int capacity() {
            return this.placementOffsets.size();
        }

        public boolean tryInsert(final @NonNull ItemStack bucket) {
            if (this.isFull()) {
                return false;
            }
            final SulfurCubeContent sulfurCubeContent = bucket.get(DataComponents.SULFUR_CUBE_CONTENT);
            final CustomData bucketEntityData = bucket.get(DataComponents.BUCKET_ENTITY_DATA);
            final Component customName = bucket.getCustomName();
            final Entry toAdd = new Entry(Optional.ofNullable(sulfurCubeContent), bucketEntityData, Optional.ofNullable(customName));
            this.entries.add(toAdd);
            return true;
        }

        public boolean trySwap(final @NonNull ItemStack bucket) {
            final SulfurCubeContent sulfurCubeContent = bucket.get(DataComponents.SULFUR_CUBE_CONTENT);
            final CustomData bucketEntityData = bucket.get(DataComponents.BUCKET_ENTITY_DATA);
            final Component customName = bucket.getCustomName();
            final Entry toAdd = new Entry(Optional.ofNullable(sulfurCubeContent), bucketEntityData, Optional.ofNullable(customName));
            final Entry toSwap = this.entries.get(this.selectedEntryIndex);
            this.entries.set(this.selectedEntryIndex, toAdd);

            // Overwrite sulfur cube bucket data
            if (toSwap.sulfurCubeContent().isPresent()) {
                bucket.set(DataComponents.SULFUR_CUBE_CONTENT, toSwap.sulfurCubeContent().get());
            }
            bucket.set(DataComponents.BUCKET_ENTITY_DATA, toSwap.bucketEntityData());
            // If the cube swapped out has custom name, name the bucket
            // Otherwise, remove the custom name component (in case the bucket has previously contained a named cube)
            if (toSwap.customName().isPresent()) {
                bucket.set(DataComponents.CUSTOM_NAME, toSwap.customName().get());
            } else {
                bucket.remove(DataComponents.CUSTOM_NAME);
            }
            return true;
        }

        @Nullable
        public ItemStack extractOne(final @NonNull ItemStack bucket) {
            if (this.isEmpty()) {
                return null;
            }
            final Entry removed = this.hasEntrySelected() ? this.entries.remove(this.selectedEntryIndex) : this.entries.removeLast();
            if (removed.sulfurCubeContent().isPresent()) {
                bucket.set(DataComponents.SULFUR_CUBE_CONTENT, removed.sulfurCubeContent().get());
            }
            bucket.set(DataComponents.BUCKET_ENTITY_DATA, removed.bucketEntityData());
            if (removed.customName().isPresent()) {
                bucket.set(DataComponents.CUSTOM_NAME, removed.customName().get());
            }

            // Refresh the index by toggling with the same index
            // If the last entry is selected to extract, the index will be automatically toggled to -1
            this.toggleSelectedItem(this.selectedEntryIndex);

            return bucket;
        }

        public void toggleSelectedItem(final int index) {
            this.selectedEntryIndex = this.selectedEntryIndex != index && !this.indexIsOutsideAllowedBounds(index) ? index : -1;
        }

        public boolean hasEntrySelected() {
            return !this.indexIsOutsideAllowedBounds(this.selectedEntryIndex);
        }

        private boolean indexIsOutsideAllowedBounds(final int index) {
            return index < 0 || index >= this.entries.size();
        }

        public @NonNull RackContents toImmutable() {
            ImmutableList.Builder<Entry> listBuilder = ImmutableList.builder();
            listBuilder.addAll(this.entries);
            return new RackContents(this.placementOffsets, listBuilder.build(), this.selectedEntryIndex);
        }
    }
}
