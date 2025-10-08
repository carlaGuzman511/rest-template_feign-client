package com.dh_mp.rest_template.client;

import com.dh_mp.rest_template.dto.CreateProductRequest;
import com.dh_mp.rest_template.dto.ProductDto;
import com.dh_mp.rest_template.dto.UpdateProductRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(name = "products-service", url = "${services.products.base-url}")
public interface ProductFeignClient {

    @GetMapping("/{id}")
    ProductDto getProductById(@PathVariable("id") Long id);

    // Mapeamos query params usando @RequestParam Map
    @GetMapping
    List<ProductDto> findProducts(@RequestParam Map<String, String> queryParams);

    @PostMapping
    ProductDto createProduct(@RequestBody CreateProductRequest rq);

    @PutMapping("/{id}")
    ProductDto updateProduct(@PathVariable("id") Long id, @RequestBody UpdateProductRequest rq);
}
