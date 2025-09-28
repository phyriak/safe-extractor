package com.poc.extractor;

import java.util.Optional;
import java.util.function.Supplier;

public final class Extractor {
    private Extractor() {
    }

    public static <T> Optional<T> get(Supplier<T> supplier) {
        try {
            return Optional.ofNullable(supplier.get());
        } catch (NullPointerException e) {
            return Optional.empty();
        }
    }

}
