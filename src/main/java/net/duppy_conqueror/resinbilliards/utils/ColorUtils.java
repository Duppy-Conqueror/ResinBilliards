package net.duppy_conqueror.resinbilliards.utils;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.ColorCollection;

import java.util.List;

public class ColorUtils {
    public static final List<DyeColor> GAMEPLAY_COLOR_ORDER = List.of(
        DyeColor.WHITE,
        DyeColor.LIGHT_GRAY,
        DyeColor.GRAY,
        DyeColor.BLACK,
        DyeColor.BROWN,
        DyeColor.RED,
        DyeColor.ORANGE,
        DyeColor.YELLOW,
        DyeColor.LIME,
        DyeColor.GREEN,
        DyeColor.CYAN,
        DyeColor.LIGHT_BLUE,
        DyeColor.BLUE,
        DyeColor.PURPLE,
        DyeColor.MAGENTA,
        DyeColor.PINK
    );

    public static <T> ColorCollection<T> createColorCollection(
        T white, T lightGray, T gray, T black, T brown, T red, T orange, T yellow,
        T lime, T green, T cyan, T lightBlue, T blue, T purple, T magenta, T pink
    ) {
        return new ColorCollection<>(
            white, orange, magenta, lightBlue, yellow, lime, pink, gray,
            lightGray, cyan, purple, blue, brown, green, red, black
        );
    }
}
