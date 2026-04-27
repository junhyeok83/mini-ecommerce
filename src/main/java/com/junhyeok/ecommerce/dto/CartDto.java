package com.junhyeok.ecommerce.dto;

import com.junhyeok.ecommerce.entity.CartItem;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

public class CartDto {

    @Getter @AllArgsConstructor @NoArgsConstructor
    public static class AddRequest {
        @NotNull
        private Long productId;
        @Min(1)
        private int quantity;
    }

    @Getter @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private Long productId;
        private String productName;
        private int price;
        private int quantity;
        private int subtotal;

        public static Response from(CartItem item) {
            return Response.builder()
                    .id(item.getId())
                    .productId(item.getProduct().getId())
                    .productName(item.getProduct().getName())
                    .price(item.getProduct().getPrice())
                    .quantity(item.getQuantity())
                    .subtotal(item.getProduct().getPrice() * item.getQuantity())
                    .build();
        }
    }
}
