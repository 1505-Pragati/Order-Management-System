package com.example.grocery.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record PurchaseOrderRequest(
        @NotBlank String customerId,
        @NotEmpty List<@Valid OrderLineRequest> items) {
}
