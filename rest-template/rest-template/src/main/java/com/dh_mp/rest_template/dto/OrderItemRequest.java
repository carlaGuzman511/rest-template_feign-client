package com.dh_mp.rest_template.dto;

import java.math.BigDecimal;

public record OrderItemRequest(Long productId, Integer quantity, BigDecimal price) {}