package com.shopstream.product.service;

import com.shopstream.product.dto.ProductRequest;
import com.shopstream.product.dto.ProductResponse;
import com.shopstream.product.dto.UpdateProductRequest;
import com.shopstream.product.entity.Product;
import com.shopstream.product.exception.DuplicateSkuException;
import com.shopstream.product.exception.ProductNotFoundException;
import com.shopstream.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;

    }


    @Transactional
    public ProductResponse create(ProductRequest  request)
    {
        String normalizedSku = normalizeSku(request.sku());

        if(productRepository.existsBySku(normalizedSku))
        {
            throw new DuplicateSkuException(normalizedSku);
        }

        Product product = new Product(
            normalizedSku,
            request.name(),
            request.description() == null ? null : request.description().trim(),
            request.price()
        );

        Product productSaved = productRepository.save(product);

        return ProductResponse.fromEntity(productSaved);
    }



    public List<ProductResponse> getAll()
    {
        return productRepository.findAll()
            .stream()
            .map(ProductResponse::fromEntity)
            .toList();
    }



    public ProductResponse getById(Long id)
    {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

        return ProductResponse.fromEntity(product);

    }



    public ProductResponse getBySku(String sku)
    {
        String normalizedSku = normalizeSku(sku);
        Product product = productRepository.findBySku(normalizedSku)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with SKU: " + normalizedSku));

        return ProductResponse.fromEntity(product);
    }



    @Transactional
    public ProductResponse update(Long id, UpdateProductRequest request)
    {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

        product.updateDetails(
            request.name().trim(),
            request.description() == null ? null : request.description().trim(),
            request.price()
        );

        Product productUpdated = productRepository.saveAndFlush(product);

        return ProductResponse.fromEntity(productUpdated);

    }



    @Transactional
    public void delete(Long id)
    {
        if(!productRepository.existsById(id))
        {
            throw new ProductNotFoundException("Product not found with id: " + id);
        }

        productRepository.deleteById(id);

    }



    private String normalizeSku(String sku)
    {
        return sku.trim().toUpperCase(Locale.ROOT);
    }
    
}
