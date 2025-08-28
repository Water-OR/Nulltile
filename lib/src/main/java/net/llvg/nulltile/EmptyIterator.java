package net.llvg.nulltile;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * An {@link Iterator Iterator} impl of no value.
 *
 * @param <T> The type for not breaking the generic system.
 */
public final class EmptyIterator<T>
  implements Iterator<T>
{
    private EmptyIterator() { }
    
    @SuppressWarnings ("rawtypes")
    static final EmptyIterator instance = new EmptyIterator();
    
    /**
     * @param <T> The type for not breaking the generic system.
     *
     * @return The default instance.
     */
    @SuppressWarnings ({ "unchecked", "unused" })
    public static <T> EmptyIterator<T> the() {
        return instance;
    }
    
    @Override
    public boolean hasNext() {
        return false;
    }
    
    @Override
    public T next() {
        throw new NoSuchElementException();
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void forEachRemaining(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
    }
}
