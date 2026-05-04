package net.duppy_conqueror.resinbilliards.utils;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.duppy_conqueror.resinbilliards.item.component.RackContents.Entry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.SulfurCubeContent;
import net.minecraft.world.phys.Vec3;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class RackContentsUtils {
    public static final List<Vec3> TRIANGULAR_3;
    public static final List<Vec3> TRIANGULAR_6;
    public static final List<Vec3> TRIANGULAR_10;
    public static final List<Vec3> TRIANGULAR_15;
    public static final List<Vec3> DIAMOND_9;

    static {
        TRIANGULAR_3 = List.of(
            Vec3.ZERO,
            createOffset(1.0F, 0, 0.5F),
            createOffset(1.0F, 0, -0.5F)
        );

        TRIANGULAR_6 = Stream.concat(TRIANGULAR_3.stream(), Stream.of(
            createOffset(2.0F, 0, 1.0F),
            createOffset(2.0F, 0, 0),
            createOffset(2.0F, 0, -1.0F)
        )).toList();

        TRIANGULAR_10 = Stream.concat(TRIANGULAR_6.stream(), Stream.of(
            createOffset(3.0F, 0, 1.5F),
            createOffset(3.0F, 0, 0.5F),
            createOffset(3.0F, 0, -0.5F),
            createOffset(3.0F, 0, -1.5F)
        )).toList();

        TRIANGULAR_15 = Stream.concat(TRIANGULAR_10.stream(), Stream.of(
            createOffset(4.0F, 0, 2.0F),
            createOffset(4.0F, 0, 1.0F),
            createOffset(4.0F, 0, 0),
            createOffset(4.0F, 0, -1.0F),
            createOffset(4.0F, 0, -2.0F)
        )).toList();

        DIAMOND_9 = Stream.concat(TRIANGULAR_6.stream(), Stream.of(
            createOffset(3.0F, 0, 0.5F),
            createOffset(3.0F, 0, -0.5F),
            createOffset(4.0F, 0, 0)
        )).toList();
    }

    private static Vec3 createOffset(double x, double y,  double z) {
        return new Vec3(x, y, z);
    }

    public static RackContents snookerSixReds(final Item red) {
        return generic(TRIANGULAR_6,
            Collections.nCopies(6, red),
            Collections.nCopies(6, Optional.empty())
        );
    }

    public static RackContents snookerTenReds(final Item red) {
        return generic(TRIANGULAR_10,
            Collections.nCopies(10, red),
            Collections.nCopies(10, Optional.empty())
        );
    }

    public static RackContents snookerFifteenReds(final Item red) {
        return generic(TRIANGULAR_15,
            Collections.nCopies(15, red),
            Collections.nCopies(15, Optional.empty())
        );
    }

    public static RackContents englishEightBallPool(final Item red, final Item yellow, final Item black) {
        //     R
        //    Y R
        //   R 8 Y
        //  Y R Y R
        // R Y Y R Y
        return generic(TRIANGULAR_15, List.of(
                red,
                yellow, red,
                red, black, yellow,
                yellow, red, yellow, red,
                red, yellow, yellow, red, yellow
            ),
            Collections.nCopies(15, Optional.empty())
        );
    }

    public static RackContents americanEightBallPool(
        final Item one, final Item two, final Item three, final Item four, final Item five, final Item six, final Item seven, final Item eight,
        final Item nine, final Item ten, final Item eleven, final Item twelve, final Item thirteen, final Item fourteen, final Item fifteen
    ) {
        //         01
        //       02  09
        //     10  08  03
        //   04  11  05  12
        // 13  06  14  15  07
        return generic(TRIANGULAR_15, List.of(
                one,
                two, nine,
                ten, eight, three,
                four, eleven, five, twelve,
                thirteen, six, fourteen, fifteen, seven
            ),
            Collections.nCopies(15, Optional.empty())
        );
    }

    public static RackContents nineBallPool(
        final Item one, final Item two, final Item three,
        final Item four, final Item five, final Item six,
        final Item seven, final Item eight, final Item nine
    ) {
        //   1
        //  3 4
        // 5 9 6
        //  7 8
        //   2
        return generic(DIAMOND_9, List.of(
                one,
                three, four,
                five, nine, six,
                seven, eight,
                two
            ),
            Collections.nCopies(9, Optional.empty())
        );
    }

    public static RackContents tenBallPool(
        final Item one, final Item two, final Item three,
        final Item four, final Item five, final Item six,
        final Item seven, final Item eight, final Item nine, final Item ten
    ) {
        //       01
        //     04  05
        //   06  10  07
        // 02  08  09  03
        return generic(TRIANGULAR_10, List.of(
                one,
                four, five,
                six, ten, seven,
                two, eight, nine, three
            ),
            Collections.nCopies(10, Optional.empty())
        );
    }

    private static RackContents generic(
        final List<Vec3> placementOffsets,
        final List<Item> equipItems,
        final List<Optional<Component>> customNames
    ) {
        if (placementOffsets.size() < equipItems.size()) {
            throw new IllegalArgumentException("Size of placementOffsets must be equal or greater than size of equipItems");
        }
        if (equipItems.size() != customNames.size()) {
            throw new IllegalArgumentException("equipItems and customNames must have the same size");
        }
        final Builder<RackContents.Entry> listBuilder = ImmutableList.builder();
        for (int i = 0; i < equipItems.size(); ++i) {
            final Item maybeEquipItem = equipItems.get(i);
            final Entry toAdd = new Entry(
                Optional.ofNullable(maybeEquipItem == null ? null : SulfurCubeContent.ofNonEmpty(maybeEquipItem.getDefaultInstance())),
                CustomData.EMPTY.update(tag -> {
                    tag.putFloat("health", 8.0F);
                    tag.putInt("age", 0);
                    tag.putBoolean("age_locked", false);
                }),
                customNames.get(i)
            );
            listBuilder.add(toAdd);
        }
        return new RackContents(placementOffsets, listBuilder.build());
    }
}
