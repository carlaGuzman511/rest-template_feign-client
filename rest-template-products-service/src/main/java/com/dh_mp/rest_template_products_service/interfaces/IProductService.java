package com.dh_mp.rest_template_products_service.interfaces;

import com.dh_mp.rest_template_products_service.dto.ProductDto;

import java.util.List;

public interface IProductService {
    ProductDto create(ProductDto dto);
    ProductDto update(Long id, ProductDto dto);
    ProductDto getById(Long id);
    List<ProductDto> getAll();
    List<ProductDto> getByCategory(String category);
}
