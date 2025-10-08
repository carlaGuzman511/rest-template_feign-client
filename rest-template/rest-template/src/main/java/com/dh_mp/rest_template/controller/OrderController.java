package com.dh_mp.rest_template.controller;

import com.dh_mp.rest_template.dto.CreateOrderRequest;
import com.dh_mp.rest_template.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/rest-template")
    public ResponseEntity<String> createOrderRt(@RequestBody CreateOrderRequest req) {
        orderService.createOrderUsingRestTemplate(req);
        return ResponseEntity.ok("Order saved (Rest Template)");
    }

    @PostMapping("/feign-client")
    public ResponseEntity<String> createOrderFeign(@RequestBody CreateOrderRequest req) {
        orderService.createOrderUsingFeign(req);
        return ResponseEntity.ok("Order saved (Feign Client)");
    }

    @GetMapping("/products/rest-template")
    public ResponseEntity<String> listProductsRt() {
        orderService.findProductsExampleRestTemplate();
        return ResponseEntity.ok("List by Rest Template (see logs)");
    }

    @GetMapping("/products/feign-client")
    public ResponseEntity<String> listProductsFeign() {
        orderService.findProductsExampleFeign();
        return ResponseEntity.ok("List by Feign Client (see logs)");
    }
}
