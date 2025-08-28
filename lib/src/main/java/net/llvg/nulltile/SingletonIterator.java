package net.llvg.nulltile;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * An {@link Iterator Iterator} impl of a single non-null value.
 *
 * @param <T> The type of the value.
 */
public final class SingletonIterator<T extends @NotNull Object>
  implements Iterator<T>
{
    private @Nullable T value;
    
    SingletonIterator(final T value) {
        this.value = value;
    }
    
    /**
     * Constructs an instance containing the given value.
     *
     * @param value The only value in the Iterator.
     * @param <T> The type of the single value.
     *
     * @return The new instance.
     *
     * @throws NullPointerException if the {@code value} is {@code null}
     */
    @SuppressWarnings ("unused")
    public static <T extends @NotNull Object> SingletonIterator<T> of(final T value) {
        return new SingletonIterator<>(Objects.requireNonNull(value, "[value] must not be null"));
    }
    
    @Override
    public boolean hasNext() {
        return value != null;
    }
    
    @Override
    public T next() {
        final @Nullable T r;
        if ((r = value) == null) throw new NoSuchElementException();
        
        value = null;
        return r;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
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
}
