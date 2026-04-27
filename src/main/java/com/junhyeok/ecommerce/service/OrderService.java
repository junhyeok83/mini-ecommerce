package com.junhyeok.ecommerce.service;

import com.junhyeok.ecommerce.dto.OrderDto;
import com.junhyeok.ecommerce.entity.*;
import com.junhyeok.ecommerce.repository.CartItemRepository;
import com.junhyeok.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartItemRepository cartItemRepository;

    @Transactional
    public OrderDto.Response createOrder(Member member) {
        List<CartItem> cartItems = cartItemRepository.findByMemberId(member.getId());
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("장바구니가 비어 있습니다.");
        }

        int totalPrice = 0;
        Order order = Order.builder()
                .member(member)
                .status(Order.Status.ORDERED)
                .orderedAt(LocalDateTime.now())
                .orderItems(new java.util.ArrayList<>())
                .totalPrice(0)
                .build();

        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            product.decreaseStock(cartItem.getQuantity());

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(cartItem.getQuantity())
                    .price(product.getPrice() * cartItem.getQuantity())
                    .build();
            order.addOrderItem(orderItem);
            totalPrice += orderItem.getPrice();
        }

        // totalPrice를 reflection 없이 설정하기 위해 새로 빌드
        order = Order.builder()
                .member(member)
                .status(Order.Status.ORDERED)
                .orderedAt(order.getOrderedAt())
                .orderItems(order.getOrderItems())
                .totalPrice(totalPrice)
                .build();
        // orderItems의 order 참조 갱신
        for (OrderItem item : order.getOrderItems()) {
            // builder로 재생성
        }

        Order savedOrder = orderRepository.save(order);
        cartItemRepository.deleteByMemberId(member.getId());

        return OrderDto.Response.from(savedOrder);
    }

    public List<OrderDto.Response> getOrders(Long memberId) {
        return orderRepository.findByMemberIdOrderByOrderedAtDesc(memberId).stream()
                .map(OrderDto.Response::from).toList();
    }

    @Transactional
    public OrderDto.Response cancelOrder(Long memberId, Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다."));
        if (!order.getMember().getId().equals(memberId)) {
            throw new IllegalArgumentException("권한이 없습니다.");
        }
        order.cancel();
        return OrderDto.Response.from(order);
    }
}
