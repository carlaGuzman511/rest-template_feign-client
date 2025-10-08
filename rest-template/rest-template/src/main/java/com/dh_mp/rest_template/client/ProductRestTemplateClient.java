package com.dh_mp.rest_template.client;

import com.dh_mp.rest_template.dto.CreateProductRequest;
import com.dh_mp.rest_template.dto.ProductDto;
import com.dh_mp.rest_template.dto.UpdateProductRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

@Component
public class ProductRestTemplateClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public ProductRestTemplateClient(RestTemplate restTemplate,
                                     @Value("${services.products.base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    // GET /api/products/{id}
    public ProductDto getProductById(Long id) {
        String url = baseUrl + "/" + id;
        ResponseEntity<ProductDto> resp = restTemplate.getForEntity(url, ProductDto.class);
        return resp.getBody();
    }

    // GET /api/products?category=electronics&minPrice=10
    public List<ProductDto> findProducts(Map<String, String> queryParams) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl);
        queryParams.forEach(builder::queryParam);
        String url = builder.toUriString();

        ResponseEntity<List<ProductDto>> resp = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ProductDto>>() {}
        );
        return resp.getBody();
    }

    // POST /api/products
    public ProductDto createProduct(CreateProductRequest rq) {
        HttpEntity<CreateProductRequest> entity = new HttpEntity<>(rq);
        ResponseEntity<ProductDto> resp = restTemplate.postForEntity(baseUrl, entity, ProductDto.class);
        return resp.getBody();
    }

    // PUT /api/products/{id}
    public ProductDto updateProduct(Long id, UpdateProductRequest rq) {
        String url = baseUrl + "/" + id;
        HttpEntity<UpdateProductRequest> entity = new HttpEntity<>(rq);
        ResponseEntity<ProductDto> resp = restTemplate.exchange(url, HttpMethod.PUT, entity, ProductDto.class);
        return resp.getBody();
    }
}
