package com.dh_mp.rest_template.dto;

import java.util.List;

public record CreateOrderRequest(Long userId, List<OrderItemRequest> items, Integer deliveryMethod) {}
