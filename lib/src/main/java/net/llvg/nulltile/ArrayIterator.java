package net.llvg.nulltile;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;

/**
 * An iterator that iterates over the elements of an array.
 *
 * @param <T> the type of the elements
 */
public final class ArrayIterator<T extends @NotNull Object>
  implements Iterator<T>
{
    private final T[] values;
    private int index = 0;
    
    ArrayIterator(final T[] values) {
        this.values = values;
    }
    
    /**
     * Constructs a new {@code ArrayIterator} containing the elements of the given array.
     *
     * @param values the array whose elements are to be iterated
     * @param <T> the type of the elements
     *
     * @return a new {@code ArrayIterator} instance
     */
    @SuppressWarnings ("unused")
    public static <T extends @NotNull Object> ArrayIterator<T> of(final T[] values) {
        Objects.requireNonNull(values, "[values] must not be null");
        
        return new ArrayIterator<>(Arrays.copyOf(values, values.length));
    }
    
    @Override
    public boolean hasNext() {
        return index < values.length;
    }
    
    @Override
    public T next() {
        if (index < values.length) return Objects.requireNonNull(values[index++]);
        
        throw new NoSuchElementException();
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void forEachRemaining(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        while (index < values.length) action.accept(Objects.requireNonNull(values[index++]));
    }
}
