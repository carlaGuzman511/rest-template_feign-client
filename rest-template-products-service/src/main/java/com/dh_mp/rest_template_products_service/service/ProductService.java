package com.dh_mp.rest_template_products_service.service;

import com.dh_mp.rest_template_products_service.dto.ProductDto;
import com.dh_mp.rest_template_products_service.entity.Product;
import com.dh_mp.rest_template_products_service.interfaces.IProductService;
import com.dh_mp.rest_template_products_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository productRepository){
        this.repository = productRepository;
    }

    private ProductDto mapToDto(Product entity) {
        return ProductDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .stock(entity.getStock())
                .build();
    }

    private Product mapToEntity(ProductDto dto) {
        return Product.builder()
                .name(dto.getName())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .stock(dto.getStock())
                .build();
    }

    @Override
    public ProductDto create(ProductDto dto) {
        Product product = repository.save(mapToEntity(dto));
        return mapToDto(product);
    }

    @Override
    public ProductDto update(Long id, ProductDto dto) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        return mapToDto(repository.save(product));
    }

    @Override
    public ProductDto getById(Long id) {
        return repository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<ProductDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<ProductDto> getByCategory(String category) {
        return repository.findByCategory(category)
                .stream()
                .map(this::mapToDto)
                .toList();
    }
}

