package com.soumith.producthub.service;

import com.soumith.producthub.dto.ProductRequest;
import com.soumith.producthub.dto.ProductResponse;
import com.soumith.producthub.entity.Product;
import com.soumith.producthub.exception.ProductNotFoundException;
import com.soumith.producthub.mapper.ProductMapper;
import com.soumith.producthub.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductService {
    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product saved = repository.save(mapper.toEntity(request));
        return ProductResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(ProductResponse::from);
    }

    @Transactional(readOnly = true)
    public ProductResponse findOne(Long id) {
        return ProductResponse.from(require(id));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = require(id);
        mapper.copyInto(request, product);
        return ProductResponse.from(repository.save(product));
    }

    public void delete(Long id) {
        repository.delete(require(id));
    }

    private Product require(Long id) {
        return repository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
}
