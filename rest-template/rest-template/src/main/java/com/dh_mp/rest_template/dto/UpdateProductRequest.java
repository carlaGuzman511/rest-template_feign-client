package com.dh_mp.rest_template.dto;

import java.math.BigDecimal;

public record UpdateProductRequest(String name, String category, BigDecimal price, Integer stock) {}
