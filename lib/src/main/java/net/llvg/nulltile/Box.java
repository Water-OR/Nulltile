package net.llvg.nulltile;

import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A utility class that wraps a value, providing a rich set of methods for handling
 * nullability and performing operations on the contained value.
 * <p>
 * Note: It's easy to convert an {@code Optional} to a {@code Box} without breaking the call chain
 * <pre>{@code
 * optional
 *   .map(Box::wrap)
 *   .orElse(Box.empty())
 * }</pre>
 * <p>
 * <b>
 * All methods will apply null check to the arguments witch are not marked as {@link Nullable Nullable},
 * event they will never be used.
 * </b>
 *
 * @param <T> Type of the value being referred.
 *
 * @see Optional Optional
 * @see Iterable Iterable
 */
@SuppressWarnings ("unused")
public final class Box<T extends @NotNull Object>
  implements Iterable<T>
{
    private final @Nullable T value;
    
    private Box(final @Nullable T value) {
        this.value = value;
    }
    
    @SuppressWarnings ("rawtypes")
    private static final Box empty = new Box<>(null);
    
    /**
     * @param <T> The type of the value.
     *
     * @return The default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public static <T> Box<T> empty() {
        return empty;
    }
    
    /**
     * Constructs a {@code Box} containing the {@code value}.
     *
     * @param value The object being referred in the result. Must not be {@code null}.
     * @param <T> The type of the value.
     *
     * @return A new instance which refers the {@code value}.
     *
     * @throws NullPointerException if the {@code value} is {@code null}.
     */
    public static <T> Box<T> of(final T value) {
        return new Box<>(Objects.requireNonNull(value, "[value] must not be null"));
    }
    
    /**
     * Constructs a {@code Box} containing the {@code value} if it is not {@code null}}.
     *
     * @param value The object being referred in the result. Might be {@code null}.
     * @param <T> The type of the value.
     *
     * @return A new instance which refers the {@code value} if it is not {@code null},
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public static <T> Box<T> wrap(final @Nullable T value) {
        return value == null ? empty : new Box<>(value);
    }
    
    /**
     * Converts the {@code optional} to {@code Box}.
     *
     * @param optional The {@code Optional} object to be converted. Must not be {@code null}.
     * @param <T> The type of the value.
     *
     * @return A new instance which refers the value being referred by the {@code optional} if it is not {@code null},
     * otherwise the default empty instance.
     *
     * @throws NullPointerException if the {@code optional} is null.
     * @see Box#wrap(Object) Box.wrap(...)
     */
    @SuppressWarnings ("OptionalUsedAsFieldOrParameterType")
    public static <T> Box<T> from(final Optional<T> optional) {
        return wrap(Objects.requireNonNull(optional, "[optional] must not be null").orElse(null));
    }
    
    /**
     * Converts {@code this} to {@code Optional}.
     *
     * @return an {@code Optional} instance which contains the value.
     *
     * @see Optional#ofNullable(Object) Optional.ofNullable(...)
     */
    public Optional<T> toOptional() {
        return Optional.ofNullable(value);
    }
    
    /**
     * An empty method for non-return call chain termination.
     */
    public void end() { /* For no-return invoke */ }
    
    /**
     * Returns if the referred value exists or not.
     *
     * @return {@code true} if the referred value exists,
     * otherwise {@code false}
     */
    public boolean isExist() {
        return value != null;
    }
    
    /**
     * Performs the {@code action} if the referred value exists.
     *
     * @param action The action being preformed if the referred value exists. Must not be {@code null}.
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public void ifExist(final Runnable action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value != null) action.run();
    }
    
    /**
     * Performs the {@code action} with the referred value if it exists.
     *
     * @param action The action being preformed if the referred value exists. Must not be {@code null}.
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public void ifExist(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value != null) action.accept(value);
    }
    
    /**
     * Performs the {@code action} if the referred value exists.
     *
     * @param action The action being preformed if the referred value exists. Must not be {@code null}.
     *
     * @return {@code this} (to keep the call chains).
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public Box<T> onExist(final Runnable action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value != null) action.run();
        return this;
    }
    
    /**
     * Performs the {@code action} with the referred value if it exists.
     *
     * @param action The action being preformed if the referred value exists. Must not be {@code null}.
     *
     * @return {@code this} (to keep the call chains).
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public Box<T> onExist(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value != null) action.accept(value);
        return this;
    }
    
    /**
     * Returns if refers no value or not.
     *
     * @return {@code true} if refers no value,
     * otherwise {@code false}
     */
    public boolean isEmpty() {
        return value == null;
    }
    
    /**
     * Performs the {@code action} if refers no value.
     *
     * @param action The action being performed if refers no value. Must not be {@code null}.
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public void ifEmpty(final Runnable action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value == null) action.run();
    }
    
    /**
     * Performs the {@code action} if refers no value.
     *
     * @param action The action being performed if refers no value. Must not be {@code null}.
     *
     * @return {@code this} (to keep the call chains).
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public Box<T> onEmpty(final Runnable action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value == null) action.run();
        return this;
    }
    
    /**
     * Performs the {@code action}.
     *
     * @param action The action being performed. Must not be {@code null}.
     *
     * @return {@code this} (to keep the call chains).
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public Box<T> also(final Runnable action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        action.run();
        return this;
    }
    
    /**
     * Performs the {@code action} with the referred value.
     * <b>The value might be {@code null}.</b>
     *
     * @param action The action being performed. Must not be {@code null}.
     *
     * @return {@code this} (to keep the call chains).
     *
     * @throws NullPointerException if the {@code action} is {@code null}.
     */
    public Box<T> also(final Consumer<? super @Nullable T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        action.accept(value);
        return this;
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise the {@code fallback} object.
     *
     * @param fallback The object being returns if refers no value. Must not be {@code null}.
     *
     * @return The referred value if it exists,
     * otherwise the {@code fallback} object.
     *
     * @throws NullPointerException if the {@code fallback} is {@code null}.
     */
    public T or(final T fallback) {
        Objects.requireNonNull(fallback, "[fallback] must not be null");
        
        return value != null ? value : fallback;
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise performs the {@code fallback} and returns the result.
     *
     * @param fallback The provider of the object being returned if refers no value.
     * Must not be or return {@code null}.
     *
     * @return The referred value if it exists,
     * otherwise the result of {@code fallback}.
     *
     * @throws NullPointerException if the {@code fallback} or its result is {@code null}.
     */
    public T or(final Supplier<? extends T> fallback) {
        Objects.requireNonNull(fallback, "[fallback] must not be null");
        
        return value != null ? value : Objects.requireNonNull(fallback.get(), "[fallback.get()] must not return null");
    }
    
    /**
     * Returns the referred value.
     * <b>The value might be {@code null}.</b>
     *
     * @return The referred value which might be {@code null}.
     */
    @Nullable
    public T orNull() {
        return value;
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise performs the {@code exception} and throws the result.
     *
     * @param exception The provider of the exception being thrown if refers no value.
     * Must not be or return {@code null}.
     * @param <X> Type of the exception thrown if refers no value.
     *
     * @return The referred value if it exists.
     *
     * @throws X if refers no value.
     * @throws NullPointerException if the {@code exception} or its result is {@code null}.
     */
    public <X extends Throwable> T orThrow(final Supplier<X> exception)
      throws X {
        Objects.requireNonNull(exception, "[exception] must not be null");
        
        if (value != null) return value;
        throw exception.get();
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise performs the {@code exception} with the formatted error message and throws the result.
     *
     * @param exception The provider of the exception being thrown if refers no value.
     * Must not be or return {@code null}.
     * @param format The format string of the error message. Must not be {@code null}.
     * @param args The argument being used in the formatting.
     * Must not be {@code null} but it may contain {@code null} value.
     * @param <X> Type of the exception thrown if refers no value.
     *
     * @return The referred value if it exists.
     *
     * @throws X if refers no value.
     * @throws NullPointerException if the {@code exception} or its result or the {@code format} or the {@code args} is {@code null}.
     * @see String#format(String, Object...) String.format(...)
     */
    public <X extends Throwable> T orThrow(final Function<String, X> exception, final String format, final @Nullable Object... args)
      throws X {
        Objects.requireNonNull(exception, "[exception] must not be null");
        Objects.requireNonNull(format, "[format] must not be null");
        Objects.requireNonNull(args, "[args] must not be null");
        
        if (value != null) return value;
        throw exception.apply(String.format(format, args));
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise throws a {@code NoSuchElementException}.
     *
     * @return The referred value if it exists.
     *
     * @throws NoSuchElementException if refers no value.
     */
    public T getExist() {
        if (value != null) return value;
        throw new NoSuchElementException();
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise throws a {@code NoSuchElementException} with the formatted error message.
     *
     * @param format The format string of the error message. Must not be {@code null}.
     * @param args The argument being used in the formatting.
     * Must not be {@code null} but it may contain {@code null} value.
     *
     * @return The referred value if it exists.
     *
     * @throws NoSuchElementException if refers no value.
     * @throws NullPointerException if the {@code format} or the {@code args} is {@code null}.
     */
    public T getExist(final String format, final @Nullable Object... args) {
        Objects.requireNonNull(format, "[format] must not be null");
        Objects.requireNonNull(args, "[args] must not be null");
        
        if (value != null) return value;
        throw new NoSuchElementException(String.format(format, args));
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise throws a {@code IllegalStateException}.
     *
     * @return The referred value if it exists.
     *
     * @throws IllegalStateException if refers no value.
     */
    public T checkExist() {
        if (value != null) return value;
        throw new IllegalStateException();
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise throws a {@code IllegalStateException} with the formatted error message.
     *
     * @param format The format string of the error message. Must not be {@code null}.
     * @param args The argument being used in the formatting.
     * Must not be {@code null} but it may contain {@code null} value.
     *
     * @return The referred value if it exists.
     *
     * @throws IllegalStateException if refers no value.
     * @throws NullPointerException if the {@code format} or the {@code args} is {@code null}.
     */
    public T checkExist(final String format, final @Nullable Object... args) {
        if (value != null) return value;
        throw new IllegalStateException(String.format(format, args));
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise throws a {@code AssertionError}.
     *
     * @return The referred value if it exists.
     *
     * @throws AssertionError if refers no value.
     */
    public T assertExist() {
        if (value != null) return value;
        throw new AssertionError();
    }
    
    /**
     * Returns the referred value if it exists,
     * otherwise throws a {@code AssertionError} with the formatted error message.
     *
     * @param format The format string of the error message. Must not be {@code null}.
     * @param args The argument being used in the formatting.
     * Must not be {@code null} but it may contain {@code null} value.
     *
     * @return The referred value if it exists.
     *
     * @throws AssertionError if refers no value.
     * @throws NullPointerException if the {@code format} or the {@code args} is {@code null}.
     */
    public T assertExist(final String format, final @Nullable Object... args) {
        if (value != null) return value;
        throw new AssertionError(String.format(format, args));
    }
    
    /**
     * Wraps the {@code mapper} and returns it if the referred value exists,
     * otherwise returns the default empty instance.
     *
     * @param mapper The object being referred by the {@code Box} being returned if the referred value exists.
     * Might be {@code null}.
     * @param <R> The type of the value referred by result.
     *
     * @return A new instance witch refers the {@code mapper} if it is not {@code null} when the referred value exists,
     * otherwise the default empty instance.
     *
     * @see Box#wrap(Object) Box.wrap(...)
     */
    @SuppressWarnings ("unchecked")
    public <R> Box<R> map(final @Nullable R mapper) {
        return value == null ? empty : wrap(mapper);
    }
    
    /**
     * Performs the {@code mapper} if the referred value exists,
     * then wraps the result and returns it,
     * otherwise returns the default empty instance.
     *
     * @param mapper The provider of the object being referred by the {@code Box} being returned if the referred value exists.
     * Must not be but may return {@code null}.
     * @param <R> The type of the value referred by result.
     *
     * @return A new instance witch refers the result of {@code mapper} if it is not {@code null} when the referred value exists,
     * otherwise the default empty instance.
     *
     * @throws NullPointerException if the {@code mapper} is {@code null}.
     * @see Box#wrap(Object) Box.wrap(...)
     */
    @SuppressWarnings ("unchecked")
    public <R> Box<R> map(final Supplier<? extends @Nullable R> mapper) {
        Objects.requireNonNull(mapper, "[mapper] must not be null");
        
        return value == null ? empty : wrap(mapper.get());
    }
    
    /**
     * Performs the {@code mapper} with the referred value if it exists,
     * then wraps the result and returns it,
     * otherwise returns the default empty instance.
     *
     * @param mapper The provider of the object being referred by the {@code Box} being returned if the referred value exists.
     * Must not be but may return {@code null}.
     * @param <R> The type of the value referred by result.
     *
     * @return A new instance witch refers the result of {@code mapper} if it is not {@code null} when the referred value exists,
     * otherwise the default empty instance.
     *
     * @throws NullPointerException if the {@code mapper} is {@code null}.
     * @see Box#wrap(Object) Box.wrap(...)
     */
    @SuppressWarnings ("unchecked")
    public <R> Box<R> map(final Function<? super T, ? extends @Nullable R> mapper) {
        Objects.requireNonNull(mapper, "[mapper] must not be null");
        
        return value == null ? empty : wrap(mapper.apply(value));
    }
    
    /**
     * Returns the {@code mapper} if the referred value exists,
     * otherwise the default empty instance.
     *
     * @param mapper The {@code Box} being returned if the referred value exists.
     * Must not be {@code null}.
     * @param <R> The type of the value referred by the result.
     *
     * @return The {@code mapper} if the referred value exists,
     * otherwise the default empty instance.
     *
     * @throws NullPointerException if the {@code mapper} is {@code null}.
     */
    @SuppressWarnings ("unchecked")
    public <R> Box<R> flatMap(final Box<R> mapper) {
        Objects.requireNonNull(mapper, "[mapper] must not be null");
        
        return value == null ? empty : mapper;
    }
    
    /**
     * Performs the {@code mapper} if the referred value exists,
     * then returns the result,
     * otherwise returns the default empty instance.
     *
     * @param mapper The provider of the {@code Box} being returned if the referred value exists.
     * Must not be or return {@code null}.
     * @param <R> The type of the value referred by the result.
     *
     * @return The result of {@code mapper} if the referred value exists,
     * otherwise the default empty instance.
     *
     * @throws NullPointerException if the {@code mapper} or its result is {@code null}.
     */
    @SuppressWarnings ("unchecked")
    public <R> Box<R> flatMap(final Supplier<Box<R>> mapper) {
        Objects.requireNonNull(mapper, "[mapper] must not be null");
        
        return value == null ? empty : Objects.requireNonNull(mapper.get(), "[mapper.get()] must not return null");
    }
    
    /**
     * Performs the {@code mapper} with the referred value if it exists,
     * then returns the result,
     * otherwise returns the default empty instance.
     *
     * @param mapper The provider of the {@code Box} being returned if the referred value exists.
     * Must not be or return {@code null}.
     * @param <R> The type of the value referred by the result.
     *
     * @return The result of {@code mapper} if the referred value exists,
     * otherwise the default empty instance.
     *
     * @throws NullPointerException if the {@code mapper} or its result is {@code null}.
     */
    @SuppressWarnings ("unchecked")
    public <R> Box<R> flatMap(final Function<? super T, Box<R>> mapper) {
        Objects.requireNonNull(mapper, "[mapper] must not be null");
        
        return value == null ? empty : Objects.requireNonNull(mapper.apply(value), "[mapper.apply(...)] must not return null");
    }
    
    /**
     * Wraps the {@code fallback} and returns it if refers no value,
     * otherwise returns {@code this}.
     *
     * @param fallback The object being referred by the {@code Box} being returned if refers no value.
     * Might be {@code null}.
     *
     * @return A new instance witch refers the {@code fallback} if it is not {@code null} when refers no value,
     * otherwise {@code this}.
     */
    public Box<T> fall(final @Nullable T fallback) {
        Objects.requireNonNull(fallback, "[fallback] must not be null");
        
        return value != null ? this : wrap(fallback);
    }
    
    /**
     * Performs the {@code fallback} if refers no value,
     * then wraps the result and returns it,
     * otherwise returns {@code this}.
     *
     * @param fallback The provider of the object being referred by the {@code Box} being returned if refers no value.
     * Must not be but may return {@code null}.
     *
     * @return A new instance witch refers the result of {@code fallback} if it is not {@code null} when refers no value,
     * otherwise {@code this}.
     *
     * @throws NullPointerException if the {@code fallback} is {@code null}.
     */
    public Box<T> fall(final Supplier<? extends @Nullable T> fallback) {
        Objects.requireNonNull(fallback, "[fallback] must not be null");
        
        return value != null ? this : wrap(fallback.get());
    }
    
    /**
     * Returns the {@code fallback} if refers no value,
     * otherwise returns {@code this}.
     *
     * @param fallback The {@code Box} being returned if refers no value.
     * Must not be {@code null}.
     *
     * @return The {@code fallback} if refers no value,
     * otherwise {@code this}.
     */
    public Box<T> flatFall(final Box<T> fallback) {
        Objects.requireNonNull(fallback, "[fallback] must not be null");
        
        return value != null ? this : fallback;
    }
    
    /**
     * Performs the {@code fallback} if refers no value,
     * then returns the result,
     * otherwise returns {@code this}.
     *
     * @param fallback The provider of the {@code Box} being returned if refers no value.
     * Must not be or return {@code null}.
     *
     * @return The result of {@code fallback} if refers no value,
     * otherwise {@code this}.
     */
    public Box<T> flatFall(final Supplier<Box<T>> fallback) {
        Objects.requireNonNull(fallback, "[fallback] must not be null");
        
        return value != null ? this : Objects.requireNonNull(fallback.get(), "[fallback.get()] must not return null");
    }
    
    /**
     * Returns {@code this} if the {@code filter} is {@code true} when the referred value exists,
     * otherwise the default empty instance.
     *
     * @param filter The boolean to determine if the value should be kept.
     *
     * @return {@code this} if the {@code filter} is {@code true} when the referred value exists,
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public Box<T> takeIf(final boolean filter) {
        return value != null && filter ? this : empty;
    }
    
    /**
     * Performs the {@code filter} if the referred value exists,
     * then returns {@code this} if the result is {@code true},
     * otherwise the default empty instance.
     *
     * @param filter The provider of the boolean to determine if the value should be kept.
     *
     * @return {@code this} if the result of {@code filter} is {@code true} when the referred value exists,
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public Box<T> takeIf(final BooleanSupplier filter) {
        Objects.requireNonNull(filter, "[filter] must not be null");
        
        return value != null && filter.getAsBoolean() ? this : empty;
    }
    
    /**
     * Performs the {@code filter} with the referred value if it exists,
     * then returns {@code this} if the result is {@code true},
     * otherwise the default empty instance.
     *
     * @param filter The provider of the boolean to determine if the value should be kept.
     *
     * @return {@code this} if the result of {@code filter} is {@code true} when the referred value exists,
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public Box<T> takeIf(final Predicate<? super T> filter) {
        Objects.requireNonNull(filter, "[filter] must not be null");
        
        return value != null && filter.test(value) ? this : empty;
    }
    
    /**
     * Returns {@code this} if the {@code filter} is {@code false} when the referred value exists,
     * otherwise the default empty instance.
     *
     * @param filter The boolean to determine if the value should be dropped.
     *
     * @return {@code this} if the {@code filter} is {@code false} when the referred value exists,
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public Box<T> dropIf(final boolean filter) {
        return value == null || filter ? empty : this;
    }
    
    /**
     * Performs the {@code filter} if the referred value exists,
     * then returns {@code this} if the result is {@code false},
     * otherwise the default empty instance.
     *
     * @param filter The provider of the boolean to determine if the value should be dropped.
     *
     * @return {@code this} if the result of {@code filter} is {@code false} when the referred value exists,
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public Box<T> dropIf(final BooleanSupplier filter) {
        Objects.requireNonNull(filter, "[filter] must not be null");
        
        return value == null || filter.getAsBoolean() ? empty : this;
    }
    
    
    /**
     * Performs the {@code filter} with the referred value if it exists,
     * then returns {@code this} if the result is {@code false},
     * otherwise the default empty instance.
     *
     * @param filter The provider of the boolean to determine if the value should be dropped.
     *
     * @return {@code this} if the result of {@code filter} is {@code false} when the referred value exists,
     * otherwise the default empty instance.
     */
    @SuppressWarnings ("unchecked")
    public Box<T> dropIf(final Predicate<? super T> filter) {
        Objects.requireNonNull(filter, "[filter] must not be null");
        
        return value == null || filter.test(value) ? empty : this;
    }
    
    @Override
    public boolean equals(final @Nullable Object o) {
        return this == o || o instanceof Box<?> && Objects.equals(value, ((Box<?>) o).value);
    }
    
    @Override
    public String toString() {
        return value == null ? "" : value.toString();
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
    
    /**
     * @return A singleton set with the referred value if it exists,
     * otherwise an empty set
     */
    public Set<T> asSet() {
        return value == null
          ? Collections.emptySet()
          : Collections.singleton(value);
    }
    
    @Override
    @SuppressWarnings ("unchecked")
    public Iterator<T> iterator() {
        return value == null
          ? EmptyIterator.instance
          : new SingletonIterator<>(value);
    }
    
    @Override
    public void forEach(final Consumer<? super T> action) {
        Objects.requireNonNull(action, "[action] must not be null");
        
        if (value != null) action.accept(value);
    }
    
    @Override
    @SuppressWarnings ("unchecked")
    public Spliterator<T> spliterator() {
        return value == null
          ? EmptySpliterator.instance
          : new SingletonSpliterator<>(value);
    }
    
    /**
     * Open a sequential stream with the spliterator without breaking the call chain
     *
     * @return A new {@code Stream} sequential
     *
     * @see Box#spliterator() Box.spliterator()
     * @see StreamSupport#stream(Spliterator, boolean) StreamSupport.stream(...)
     */
    public Stream<T> stream() {
        return StreamSupport.stream(spliterator(), false);
    }
}
