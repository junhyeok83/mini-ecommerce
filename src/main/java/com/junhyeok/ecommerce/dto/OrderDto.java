package com.junhyeok.ecommerce.dto;

import com.junhyeok.ecommerce.entity.Order;
import com.junhyeok.ecommerce.entity.OrderItem;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

public class OrderDto {

    @Getter @AllArgsConstructor @Builder
    public static class Response {
        private Long id;
        private int totalPrice;
        private String status;
        private LocalDateTime orderedAt;
        private List<ItemResponse> items;

        public static Response from(Order order) {
            return Response.builder()
                    .id(order.getId())
                    .totalPrice(order.getTotalPrice())
                    .status(order.getStatus().name())
                    .orderedAt(order.getOrderedAt())
                    .items(order.getOrderItems().stream()
                            .map(ItemResponse::from).toList())
                    .build();
        }
    }

    @Getter @AllArgsConstructor @Builder
    public static class ItemResponse {
        private String productName;
        private int quantity;
        private int price;

        public static ItemResponse from(OrderItem item) {
            return ItemResponse.builder()
                    .productName(item.getProduct().getName())
                    .quantity(item.getQuantity())
                    .price(item.getPrice())
                    .build();
        }
    }
}
