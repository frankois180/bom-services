package com.quanta.bom.infrastructure.adapter.in.web.controller;

import com.quanta.bom.domain.port.in.AddMaterialUseCase;
import com.quanta.bom.domain.port.in.CreateProductUseCase;
import com.quanta.bom.infrastructure.adapter.in.web.request.AddMaterialRequest;
import com.quanta.bom.infrastructure.adapter.in.web.response.BomItemResponse;
import com.quanta.bom.infrastructure.adapter.in.web.request.CreateProductRequest;
import com.quanta.bom.infrastructure.adapter.in.web.response.ProductResponse;
import com.quanta.bom.infrastructure.adapter.in.web.mapper.BomItemResponseMapper;
import com.quanta.bom.infrastructure.adapter.in.web.mapper.ProductResponseMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final CreateProductUseCase createProductUseCase;
    private final AddMaterialUseCase addMaterialUseCase;

    public ProductController(CreateProductUseCase createProductUseCase, AddMaterialUseCase addMaterialUseCase) {
        this.createProductUseCase = createProductUseCase;
        this.addMaterialUseCase = addMaterialUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request) {
        return createProductUseCase.create(request.name()).map(ProductResponseMapper::toResponse);
    }

    @PostMapping("/{productId}/materials")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<BomItemResponse> addMaterial(
            @PathVariable Long productId,
            @Valid @RequestBody AddMaterialRequest request) {
        return addMaterialUseCase
                .addMaterial(productId, request.material(), request.quantity())
                .map(BomItemResponseMapper::toResponse);
    }
}
