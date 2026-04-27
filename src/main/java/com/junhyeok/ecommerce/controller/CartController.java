package com.junhyeok.ecommerce.controller;

import com.junhyeok.ecommerce.dto.CartDto;
import com.junhyeok.ecommerce.entity.Member;
import com.junhyeok.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartDto.Response> addToCart(
            @AuthenticationPrincipal Member member,
            @Valid @RequestBody CartDto.AddRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cartService.addToCart(member, request));
    }

    @GetMapping
    public ResponseEntity<List<CartDto.Response>> getCart(@AuthenticationPrincipal Member member) {
        return ResponseEntity.ok(cartService.getCart(member.getId()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeItem(
            @AuthenticationPrincipal Member member,
            @PathVariable Long id) {
        cartService.removeItem(member.getId(), id);
        return ResponseEntity.noContent().build();
    }
}
