package net.duppy_conqueror.resinbilliards.utils;

import java.util.function.Consumer;
import java.util.function.Function;

public class FunctionUtils {
    public static <T> Consumer<T> consumeNonNullOnly(final Consumer<T> consumer) {
        return (obj) -> {
            if (obj != null) {
                consumer.accept(obj);
            }
        };
    }

    public static <S, T> Consumer<S> consumeNonNullOnly(final Consumer<T> consumer, final Function<S, T> function) {
        return (sObj) -> {
            final T tObj = function.apply(sObj);
            if (tObj != null) {
                consumer.accept(tObj);
            }
        };
    }
}
