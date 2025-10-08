package com.dh_mp.rest_template.service;

import com.dh_mp.rest_template.client.ProductFeignClient;
import com.dh_mp.rest_template.client.ProductRestTemplateClient;
import com.dh_mp.rest_template.dto.CreateOrderRequest;
import com.dh_mp.rest_template.dto.OrderItemRequest;
import com.dh_mp.rest_template.dto.ProductDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {

    private final ProductRestTemplateClient rtClient;
    private final ProductFeignClient feignClient;

    public OrderService(ProductRestTemplateClient rtClient, ProductFeignClient feignClient) {
        this.rtClient = rtClient;
        this.feignClient = feignClient;
    }

    public void createOrderUsingRestTemplate(CreateOrderRequest req) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest it : req.items()) {
            ProductDto prod = rtClient.getProductById(it.productId());
            if (prod == null) throw new IllegalStateException("Product not found: " + it.productId());
            if (prod.stock() < it.quantity()) throw new IllegalStateException("Insufficient stock for " + it.productId());
            total = total.add(prod.price().multiply(BigDecimal.valueOf(it.quantity())));
        }

        System.out.println("Order saved (Rest Template) total = " + total);
    }

    public void createOrderUsingFeign(CreateOrderRequest req) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequest it : req.items()) {
            ProductDto prod = feignClient.getProductById(it.productId());
            if (prod == null) throw new IllegalStateException("Product not found: " + it.productId());
            if (prod.stock() < it.quantity()) throw new IllegalStateException("Insufficient stock for " + it.productId());
            total = total.add(prod.price().multiply(BigDecimal.valueOf(it.quantity())));
        }
        System.out.println("Order saved (Feign Client) total = " + total);
    }

    public void findProductsExampleRestTemplate() {
        Map<String,String> params = new HashMap<>();
        params.put("category","electronics");
        params.put("minPrice","10");
        var prods = rtClient.findProducts(params);
        prods.forEach(p -> System.out.println(p));
    }

    public void findProductsExampleFeign() {
        Map<String,String> params = new HashMap<>();
        params.put("category","electronics");
        params.put("minPrice","10");
        var prods = feignClient.findProducts(params);
        prods.forEach(p -> System.out.println(p));
    }
}