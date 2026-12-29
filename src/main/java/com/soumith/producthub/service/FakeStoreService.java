package com.soumith.producthub.service;

import com.soumith.producthub.client.FakeStoreClient;
import com.soumith.producthub.client.FakeStoreClient.RemoteProduct;
import org.springframework.stereotype.Service;
import java.util.List;

/** Read-only access to the external catalogue; no database work happens here. */
@Service
public class FakeStoreService {
    private final FakeStoreClient client;

    public FakeStoreService(FakeStoreClient client) {
        this.client = client;
    }

    public List<RemoteProduct> findAll() {
        return client.findAll();
    }

    public RemoteProduct findById(Long id) {
        return client.findById(id);
    }
}
