package com.dh_mp.rest_template_products_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {
    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer stock;
}

