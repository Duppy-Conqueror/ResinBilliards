package net.duppy_conqueror.resinbilliards.item.component;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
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

    public RackContents(final @NonNull List<Vec3> placementOffsets, final @NonNull List<Entry> entries) {
        if (placementOffsets.size() < entries.size()) {
            throw new IllegalArgumentException("Size of 'placement_offsets' must be equal or greater than size of 'entries'");
        }
        this.placementOffsets = placementOffsets;
        this.entries = entries;
    }

    public RackContents(final @NonNull List<Vec3> placementOffsets) {
        this(placementOffsets, List.of());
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

        public Mutable(final @NonNull RackContents contents) {
            this.placementOffsets = contents.placementOffsets;
            this.entries = new ArrayList<>(contents.entries);
        }

        public Mutable clearEntities() {
            this.entries.clear();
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

        @Nullable
        public ItemStack extractOne(final @NonNull ItemStack bucket) {
            if (this.isEmpty()) {
                return null;
            }
            final Entry last = this.entries.removeLast();
            if (last.sulfurCubeContent().isPresent()) {
                bucket.set(DataComponents.SULFUR_CUBE_CONTENT, last.sulfurCubeContent().get());
            }
            bucket.set(DataComponents.BUCKET_ENTITY_DATA, last.bucketEntityData());
            if (last.customName().isPresent()) {
                bucket.set(DataComponents.CUSTOM_NAME, last.customName().get());
            }
            return bucket;
        }

        public @NonNull RackContents toImmutable() {
            ImmutableList.Builder<Entry> listBuilder = ImmutableList.builder();
            listBuilder.addAll(this.entries);
            return new RackContents(this.placementOffsets, listBuilder.build());
        }
    }
}
