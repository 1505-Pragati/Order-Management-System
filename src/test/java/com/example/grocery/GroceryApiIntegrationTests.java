package com.example.grocery;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class GroceryApiIntegrationTests {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createsReadsUpdatesAndDeletesOrderAndRelatedRecords() throws Exception {
        MvcResult customerResult = mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Asha Patel","email":"asha-%s@example.com","phone":"555-0100","address":"12 Market Street"}
                                """.formatted(System.nanoTime())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Asha Patel"))
                .andReturn();
        String customerId = idFrom(customerResult);

        MvcResult itemResult = mockMvc.perform(post("/api/grocery-items")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Apples","description":"Fresh","price":2.49,"stockQuantity":30}
                                """))
                .andExpect(status().isCreated())
                .andReturn();
        String itemId = idFrom(itemResult);

        String orderJson = """
                {"customerId":"%s","items":[{"groceryItemId":"%s","quantity":3}]}
                """.formatted(customerId, itemId);
        MvcResult orderResult = mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(orderJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerId").value(customerId))
                .andExpect(jsonPath("$.items[0].quantity").value(3))
                .andReturn();
        String orderId = idFrom(orderResult);

        mockMvc.perform(get("/api/orders/{id}", orderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items[0].name").value("Apples"));

        mockMvc.perform(delete("/api/customers/{id}", customerId)).andExpect(status().isConflict());
        mockMvc.perform(delete("/api/grocery-items/{id}", itemId)).andExpect(status().isConflict());

        mockMvc.perform(put("/api/orders/{id}", orderId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"customerId":"%s","items":[{"groceryItemId":"%s","quantity":5}]}
                                """.formatted(customerId, itemId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items[0].quantity").value(5));

        mockMvc.perform(delete("/api/orders/{id}", orderId)).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/customers/{id}", customerId)).andExpect(status().isNoContent());
        mockMvc.perform(delete("/api/grocery-items/{id}", itemId)).andExpect(status().isNoContent());
    }

    @Test
    void returnsNotFoundAndValidatesRequestBodies() throws Exception {
        mockMvc.perform(get("/api/customers/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Customer with id 999999 was not found"));

        mockMvc.perform(post("/api/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"","email":"not-an-email"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    private String idFrom(MvcResult result) throws Exception {
        JsonNode response = objectMapper.readTree(result.getResponse().getContentAsString());
        return response.get("id").asText();
    }
}
