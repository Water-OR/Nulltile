package net.llvg.nulltile;

import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.intellij.lang.annotations.MagicConstant;
import org.jetbrains.annotations.Nullable;

/**
 * A {@link Spliterator Spliterator} impl of no value.
 *
 * @param <T> The type for not breaking the generic system.
 */
@SuppressWarnings ("unused")
public final class EmptySpliterator<T>
  implements Spliterator<T>
{
    @MagicConstant (flagsFromClass = Spliterator.class)
    private static final int FLAGS = NONNULL | SIZED | SUBSIZED | IMMUTABLE | DISTINCT | ORDERED;
    
    private EmptySpliterator() { }
    
    @SuppressWarnings ("rawtypes")
    static final EmptySpliterator instance = new EmptySpliterator();
    
    /**
     * @param <T> The type for not breaking the generic system.
     *
     * @return The default instance.
     */
    @SuppressWarnings ({ "unchecked", "unused" })
    public static <T> EmptySpliterator<T> the() {
        return instance;
    }
    
    @Override
    public boolean tryAdvance(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        return false;
    }
    
    @Override
    public void forEachRemaining(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
    }
    
    @Override
    public @Nullable Spliterator<T> trySplit() {
        return null;
    }
    
    @Override
    public long estimateSize() {
        return 0;
    }
    
    @Override
    public long getExactSizeIfKnown() {
        return 0;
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
