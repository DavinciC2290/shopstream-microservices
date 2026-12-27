package com.shopstream.product.controller;

import com.shopstream.product.dto.ProductRequest;
import com.shopstream.product.dto.ProductResponse;
import com.shopstream.product.dto.UpdateProductRequest;
import com.shopstream.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService = productService;
    }


    @PostMapping 
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody  ProductRequest request)
    {
        ProductResponse productCreated = productService.create(request);
        
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(productCreated.id())
                .toUri();

        return ResponseEntity.created(location).body(productCreated);
    }



    @GetMapping 
    public ResponseEntity<List<ProductResponse>> getAll()
    {
        return ResponseEntity.ok(productService.getAll());
    }



    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable  Long id)
    {
        return ResponseEntity.ok(productService.getById(id));

    }


    @GetMapping("/sku/{sku}")
    public ResponseEntity<ProductResponse> getBySku(@PathVariable String sku)
    {
        return ResponseEntity.ok(productService.getBySku(sku));

    }


    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
        @PathVariable Long id,
        @Valid @RequestBody UpdateProductRequest request
    )
    {
        return ResponseEntity.ok(productService.update(id, request));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }








}
