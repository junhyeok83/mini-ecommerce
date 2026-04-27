package com.junhyeok.ecommerce.controller;

import com.junhyeok.ecommerce.dto.OrderDto;
import com.junhyeok.ecommerce.entity.Member;
import com.junhyeok.ecommerce.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto.Response> createOrder(@AuthenticationPrincipal Member member) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(member));
    }

    @GetMapping
    public ResponseEntity<List<OrderDto.Response>> getOrders(@AuthenticationPrincipal Member member) {
        return ResponseEntity.ok(orderService.getOrders(member.getId()));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderDto.Response> cancelOrder(
            @AuthenticationPrincipal Member member,
            @PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancelOrder(member.getId(), id));
    }
}
