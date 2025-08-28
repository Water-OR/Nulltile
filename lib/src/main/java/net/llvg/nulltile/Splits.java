package net.llvg.nulltile;

import java.util.Arrays;
import java.util.Spliterator;
import org.jetbrains.annotations.Nullable;

/**
 * Utility class for creating spliterators.
 */
@SuppressWarnings ("unused")
public final class Splits {
    private Splits() { }
    
    /**
     * Returns an empty spliterator.
     *
     * @param <T> the type of the elements
     *
     * @return an empty spliterator
     */
    @SuppressWarnings ("unchecked")
    public static <T> Spliterator<T> of() {
        return EmptySpliterator.instance;
    }
    
    /**
     * Returns a spliterator that contains a single element.
     *
     * @param value the element to be held by the spliterator
     * @param <T> the type of the element
     *
     * @return a singleton spliterator
     */
    public static <T> Spliterator<T> of(final @Nullable T value) {
        return value == null ? of() : new SingletonSpliterator<>(value);
    }
    
    private static <T> Spliterator<T> ofTrust(final @Nullable T[] values, final int begin, final int end) {
        switch (end - begin) {
            case 0:
                return of();
            case 1:
                return of(values[0]);
        }
        @SuppressWarnings ("unchecked")
        final T[] r = (T[]) new Object[end - begin];
        
        int count = 0;
        for (int i = begin; i < end; ) {
            final @Nullable T value;
            if ((value = values[i++]) != null) r[count++] = value;
        }
        
        switch (Math.min(count, r.length)) {
            case 0:
                return of();
            case 1:
                return of(r[0]);
        }
        return new ArraySpliterator<>(Arrays.copyOf(r, count));
    }
    
    /**
     * Returns a spliterator that contains the non-null elements of the given array.
     *
     * @param values the array whose non-null elements are to be spliterated
     * @param <T> the type of the elements
     *
     * @return an array spliterator
     */
    public static <T> Spliterator<T> of(final @Nullable T @Nullable [] values) {
        return values == null || values.length == 0 ? of() : ofTrust(values, 0, values.length);
    }
    
    /**
     * Returns a spliterator that contains the non-null elements of the given array, in the specified range.
     *
     * @param values the array whose non-null elements are to be spliterated
     * @param begin the first index (inclusive) to be included in the spliterator
     * @param end the last index (exclusive) not to be included in the spliterator
     * @param <T> the type of the elements
     *
     * @return an array spliterator
     */
    public static <T> Spliterator<T> of(final @Nullable T @Nullable [] values, final int begin, final int end) {
        if (values == null) return of();
        
        final int fence = Math.min(values.length, end);
        return fence <= begin ? of() : ofTrust(values, begin, fence);
    }
}
