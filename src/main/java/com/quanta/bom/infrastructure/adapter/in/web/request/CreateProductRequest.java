package com.quanta.bom.infrastructure.adapter.in.web.request;

import jakarta.validation.constraints.NotBlank;

public record CreateProductRequest(@NotBlank String name) {
}
