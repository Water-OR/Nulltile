package net.llvg.nulltile;

import java.util.Arrays;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.intellij.lang.annotations.MagicConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A spliterator that can iterate and partition elements of an array.
 *
 * @param <T> the type of the elements
 */
public final class ArraySpliterator<T extends @NotNull Object>
  implements Spliterator<T>
{
    @MagicConstant (flagsFromClass = Spliterator.class)
    private static final int FLAGS = NONNULL | SIZED | SUBSIZED | IMMUTABLE | DISTINCT | ORDERED;
    
    private final T[] values;
    private int index;
    private final int fence;
    
    private ArraySpliterator(final T[] values, final int index, final int fence) {
        this.values = values;
        this.index = index;
        this.fence = fence;
    }
    
    ArraySpliterator(final T[] values) {
        this(values, 0, values.length);
    }
    
    /**
     * Constructs a new {@code ArraySpliterator} containing the elements of the given array.
     *
     * @param values the array whose elements are to be split and iterated
     * @param <T> the type of the elements
     *
     * @return a new {@code ArraySpliterator} instance
     */
    @SuppressWarnings ("unused")
    public static <T extends @NotNull Object> ArraySpliterator<T> of(final T[] values) {
        Objects.requireNonNull(values, "[values] must not be null");
        return new ArraySpliterator<>(Arrays.copyOf(values, values.length));
    }
    
    @Override
    public boolean tryAdvance(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (index >= fence) return false;
        
        action.accept(Objects.requireNonNull(values[index++]));
        return true;
    }
    
    @Override
    public void forEachRemaining(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        while (index < fence) action.accept(Objects.requireNonNull(values[index++]));
    }
    
    @Override
    public @Nullable Spliterator<T> trySplit() {
        final int half = fence - index >>> 1;
        if (half < 8) return null;
        
        final Spliterator<T> r = new ArraySpliterator<>(values, index, index + half);
        index += half;
        return r;
    }
    
    @Override
    public long estimateSize() {
        return fence - index;
    }
    
    @Override
    public long getExactSizeIfKnown() {
        return fence - index;
    }
    
    @Override
    public int characteristics() {
        return FLAGS;
    }
    
    @Override
    public boolean hasCharacteristics(int characteristics) {
        return (FLAGS & characteristics) == characteristics;
    }
}
