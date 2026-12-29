package com.soumith.producthub.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.Set;

/** Validates the sort options and builds the page request. */
final class ProductPaging {
    private static final Set<String> SORT_FIELDS = Set.of("id", "title", "price", "category");

    private ProductPaging() {}

    static Pageable of(int page, int size, String sortBy, String direction) {
        if (!SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException("sortBy must be one of: id, title, price, category");
        }
        Sort.Direction order = switch (direction.toLowerCase()) {
            case "asc" -> Sort.Direction.ASC;
            case "desc" -> Sort.Direction.DESC;
            default -> throw new IllegalArgumentException("direction must be asc or desc");
        };
        return PageRequest.of(page, size, Sort.by(order, sortBy));
    }
}
