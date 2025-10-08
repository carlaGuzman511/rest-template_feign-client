package com.dh_mp.rest_template.dto;

import java.math.BigDecimal;

public record ProductDto(Long id, String name, String category, BigDecimal price, Integer stock) {}
