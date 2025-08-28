package net.llvg.nulltile;

import java.util.Arrays;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;

/**
 * Utility class for creating iterators.
 */
@SuppressWarnings ("unused")
public final class Iters {
    private Iters() { }
    
    /**
     * Returns an empty iterator.
     *
     * @param <T> the type of the elements
     *
     * @return an empty iterator
     */
    @SuppressWarnings ("unchecked")
    public static <T> Iterator<T> of() {
        return EmptyIterator.instance;
    }
    
    /**
     * Returns an iterator that contains a single element.
     *
     * @param value the element to be held by the iterator
     * @param <T> the type of the element
     *
     * @return a singleton iterator
     */
    public static <T> Iterator<T> of(final @Nullable T value) {
        return value == null ? of() : new SingletonIterator<>(value);
    }
    
    private static <T> Iterator<T> ofTrust(final @Nullable T[] values, final int begin, final int end) {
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
        return new ArrayIterator<>(Arrays.copyOf(r, count));
    }
    
    /**
     * Returns an iterator that contains the non-null elements of the given array.
     *
     * @param values the array whose non-null elements are to be iterated
     * @param <T> the type of the elements
     *
     * @return an array iterator
     */
    public static <T> Iterator<T> of(final @Nullable T @Nullable [] values) {
        return values == null || values.length == 0 ? of() : ofTrust(values, 0, values.length);
    }
    
    /**
     * Returns an iterator that contains the non-null elements of the given array, in the specified range.
     *
     * @param values the array whose non-null elements are to be iterated
     * @param begin the first index (inclusive) to be included in the iterator
     * @param end the last index (exclusive) not to be included in the iterator
     * @param <T> the type of the elements
     *
     * @return an array iterator
     */
    public static <T> Iterator<T> of(final @Nullable T @Nullable [] values, final int begin, final int end) {
        if (values == null) return of();
        
        final int fence = Math.min(values.length, end);
        return fence <= begin ? of() : ofTrust(values, begin, fence);
    }
}
