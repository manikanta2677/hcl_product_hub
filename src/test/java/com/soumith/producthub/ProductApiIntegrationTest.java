package com.soumith.producthub;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApiIntegrationTest {
    @Autowired private MockMvc mvc;

    @Test void createAndReadProduct() throws Exception {
        String body = "{\"title\":\"Desk Lamp\",\"price\":899.00,\"category\":\"home\",\"description\":\"LED desk lamp\",\"imageUrl\":\"https://example.com/lamp.jpg\"}";
        String response = mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").isNumber()).andReturn().getResponse().getContentAsString();
        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id").toString();
        mvc.perform(get("/api/products/{id}", id)).andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Desk Lamp"));
    }

    @Test void rejectsInvalidProductInput() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\" \",\"price\":-2,\"category\":\"\",\"description\":\"\",\"imageUrl\":\"bad\"}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.validationErrors").exists());
    }

    @Test void returnsNotFoundForUnknownProduct() throws Exception {
        mvc.perform(get("/api/products/987654321")).andExpect(status().isNotFound()).andExpect(jsonPath("$.status").value(404));
    }

    @Test void validatesPaginationParameters() throws Exception {
        mvc.perform(get("/api/products").param("page", "-1").param("size", "200"))
                .andExpect(status().isBadRequest());
    }
}
