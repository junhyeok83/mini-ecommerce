package com.junhyeok.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor @Builder
public class Order {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Builder.Default
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @Column(nullable = false)
    private int totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    private LocalDateTime orderedAt;

    public enum Status {
        ORDERED, PAID, SHIPPED, DELIVERED, CANCELLED
    }

    public void addOrderItem(OrderItem item) {
        orderItems.add(item);
    }

    public void cancel() {
        if (this.status != Status.ORDERED) {
            throw new IllegalStateException("주문 취소가 불가능한 상태입니다.");
        }
        this.status = Status.CANCELLED;
        for (OrderItem item : orderItems) {
            item.getProduct().decreaseStock(-item.getQuantity());
        }
    }
}
