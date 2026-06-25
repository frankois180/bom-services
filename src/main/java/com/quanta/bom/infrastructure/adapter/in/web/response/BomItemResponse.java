package com.quanta.bom.infrastructure.adapter.in.web.response;

import java.math.BigDecimal;

public record BomItemResponse(Long id, Long productId, String material, BigDecimal quantity) {
}
