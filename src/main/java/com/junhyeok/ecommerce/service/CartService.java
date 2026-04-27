package com.junhyeok.ecommerce.service;

import com.junhyeok.ecommerce.dto.CartDto;
import com.junhyeok.ecommerce.entity.CartItem;
import com.junhyeok.ecommerce.entity.Member;
import com.junhyeok.ecommerce.entity.Product;
import com.junhyeok.ecommerce.repository.CartItemRepository;
import com.junhyeok.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    @Transactional
    public CartDto.Response addToCart(Member member, CartDto.AddRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다."));

        CartItem cartItem = cartItemRepository
                .findByMemberIdAndProductId(member.getId(), product.getId())
                .map(existing -> {
                    existing.changeQuantity(existing.getQuantity() + request.getQuantity());
                    return existing;
                })
                .orElseGet(() -> CartItem.builder()
                        .member(member)
                        .product(product)
                        .quantity(request.getQuantity())
                        .build());

        return CartDto.Response.from(cartItemRepository.save(cartItem));
    }

    public List<CartDto.Response> getCart(Long memberId) {
        return cartItemRepository.findByMemberId(memberId).stream()
                .map(CartDto.Response::from).toList();
    }

    @Transactional
    public void removeItem(Long memberId, Long cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new IllegalArgumentException("장바구니 항목을 찾을 수 없습니다."));
        if (!item.getMember().getId().equals(memberId)) {
            throw new IllegalArgumentException("권한이 없습니다.");
        }
        cartItemRepository.delete(item);
    }
}
