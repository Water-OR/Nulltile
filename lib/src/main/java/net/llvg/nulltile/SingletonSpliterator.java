package net.llvg.nulltile;

import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.intellij.lang.annotations.MagicConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A spliterator that contains exactly one element.
 *
 * @param <T> the type of the single element
 */
public class SingletonSpliterator<T extends @NotNull Object>
  implements Spliterator<T>
{
    @MagicConstant (flagsFromClass = Spliterator.class)
    private static final int FLAGS = NONNULL | SIZED | SUBSIZED | IMMUTABLE | DISTINCT | ORDERED;
    
    private @Nullable T value;
    
    SingletonSpliterator(final T value) {
        this.value = value;
    }
    
    /**
     * Constructs a new {@code SingletonSpliterator} containing the given value.
     *
     * @param value the value to be held by the spliterator
     * @param <T> the type of the value
     *
     * @return a new {@code SingletonSpliterator} instance
     */
    @SuppressWarnings ("unused")
    public static <T extends @NotNull Object> SingletonSpliterator<T> of(final T value) {
        return new SingletonSpliterator<>(Objects.requireNonNull(value, "[value] must not be null"));
    }
    
    @Override
    public boolean tryAdvance(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        final @Nullable T r;
        if ((r = value) == null) return false;
        
        value = null;
        action.accept(r);
        return true;
    }
    
    @Override
    public void forEachRemaining(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        final @Nullable T r;
        if ((r = value) != null) {
            value = null;
            action.accept(r);
        }
    }
    
    @Override
    public @Nullable Spliterator<T> trySplit() {
        return null;
    }
    
    @Override
    public long estimateSize() {
        return value == null ? 0 : 1;
    }
    
    @Override
    public long getExactSizeIfKnown() {
        return value == null ? 0 : 1;
    }
    
    @Override
    public int characteristics() {
        return FLAGS;
    }
    
    @Override
    public boolean hasCharacteristics(final int characteristics) {
        return (FLAGS & characteristics) == characteristics;
    }
}
