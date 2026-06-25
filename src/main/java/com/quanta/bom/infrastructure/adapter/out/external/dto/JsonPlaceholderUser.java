package com.quanta.bom.infrastructure.adapter.out.external.dto;

public record JsonPlaceholderUser(
        Long id,
        String name,
        String email,
        String phone
) {
}
