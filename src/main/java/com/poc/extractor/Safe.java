package com.poc.extractor;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public final class Safe {
    private Safe() {}

    /** Start a null-safe fluent chain from any value (can be null). */
    public static <T> Chain<T> of(T value) {
        return new Chain<>(value);
    }

    /** One-liner helper for deep access with a lambda. */
    public static <T> Optional<T> get(Supplier<T> supplier) {
        try {
            return Optional.ofNullable(supplier.get());
        } catch (NullPointerException e) {
            return Optional.empty();
        }
    }

    /** Internal carrier for fluent chaining. */
    public static final class Chain<T> {
        private final T value;

        private Chain(T value) { this.value = value; }

        /** Step into the next property. If current value is null, remains null. */
        public <R> Chain<R> then(Function<? super T, ? extends R> accessor) {
            if (value == null) return new Chain<>(null);
            try {
                return new Chain<>(accessor.apply(value));
            } catch (NullPointerException e) {
                // If the accessor throws NPE (e.g., inside a getter), convert to null.
                return new Chain<>(null);
            }
        }

        /** Step using an accessor that already returns Optional. */
        public <R> Chain<R> thenOpt(Function<? super T, Optional<R>> accessor) {
            if (value == null) return new Chain<>(null);
            try {
                return new Chain<>(accessor.apply(value).orElse(null));
            } catch (NullPointerException e) {
                return new Chain<>(null);
            }
        }

        /** Keep value only if predicate is true; otherwise become null. */
        public Chain<T> filter(java.util.function.Predicate<? super T> predicate) {
            if (value == null) return this;
            try {
                return predicate.test(value) ? this : new Chain<>(null);
            } catch (NullPointerException e) {
                return new Chain<>(null);
            }
        }

        /** Convert to Optional. */
        public Optional<T> toOptional() { return Optional.ofNullable(value); }

        /** Unwrap with fallback. */
        public T orElse(T fallback) { return value != null ? value : fallback; }

        /** Unwrap (may be null). */
        public T orNull() { return value; }

        /** Is the chain still carrying a non-null value? */
        public boolean isPresent() { return value != null; }
    }
}
