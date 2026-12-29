package com.soumith.producthub.mapper;

import com.soumith.producthub.dto.ProductRequest;
import com.soumith.producthub.entity.Product;
import org.springframework.stereotype.Component;

/** Converts request data into entities, trimming text on the way. */
@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        return new Product(request.title().trim(), request.price(), request.category().trim(),
                request.description().trim(), optionalText(request.imageUrl()));
    }

    public void copyInto(ProductRequest request, Product product) {
        product.update(request.title().trim(), request.price(), request.category().trim(),
                request.description().trim(), optionalText(request.imageUrl()));
    }

    private String optionalText(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
