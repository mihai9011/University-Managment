package com.example.universitymanagement.service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

final class ListQuerySupport {
    private ListQuerySupport() {}

    static String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    static boolean matches(String value, String filter) {
        String normalizedFilter = normalize(filter);
        return normalizedFilter.isEmpty()
                || value != null && normalize(value).contains(normalizedFilter);
    }

    static Comparator<String> textOrder() {
        return Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER);
    }

    static <T> List<T> filterAndSort(List<T> values, Predicate<? super T> filter,
                                    Comparator<? super T> ascendingComparator, String direction) {
        Comparator<? super T> comparator = "desc".equals(normalize(direction))
                ? ascendingComparator.reversed()
                : ascendingComparator;
        return values.stream().filter(filter).sorted(comparator).toList();
    }
}