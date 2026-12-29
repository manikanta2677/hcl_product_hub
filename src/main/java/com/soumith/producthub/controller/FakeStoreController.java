package com.soumith.producthub.controller;

import com.soumith.producthub.client.FakeStoreClient.RemoteProduct;
import com.soumith.producthub.service.FakeStoreService;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fakestore/products")
@Validated
public class FakeStoreController {
    private final FakeStoreService service;

    public FakeStoreController(FakeStoreService service) {
        this.service = service;
    }

    @GetMapping
    public List<RemoteProduct> fakeStoreProducts() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public RemoteProduct fakeStoreProduct(@PathVariable @Positive Long id) {
        return service.findById(id);
    }
}
