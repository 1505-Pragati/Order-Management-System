package com.example.grocery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OrderLineRequest(@NotBlank String groceryItemId, @NotNull @Positive Integer quantity) {
}
