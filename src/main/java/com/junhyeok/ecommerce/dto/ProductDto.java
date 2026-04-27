package com.junhyeok.ecommerce.dto;

import com.junhyeok.ecommerce.entity.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class ProductDto {

    @Getter @AllArgsConstructor @NoArgsConstructor
    public static class CreateRequest {
        @NotBlank
        private String name;
        private String description;
        @Min(0)
        private int price;
        @Min(0)
        private int stock;
        private String imageUrl;
    }

    @Getter @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private String name;
        private String description;
        private int price;
        private int stock;
        private String imageUrl;

        public static Response from(Product product) {
            return Response.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .description(product.getDescription())
                    .price(product.getPrice())
                    .stock(product.getStock())
                    .imageUrl(product.getImageUrl())
                    .build();
        }
    }
}
