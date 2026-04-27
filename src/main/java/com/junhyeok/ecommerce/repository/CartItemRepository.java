package com.junhyeok.ecommerce.repository;

import com.junhyeok.ecommerce.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByMemberId(Long memberId);
    Optional<CartItem> findByMemberIdAndProductId(Long memberId, Long productId);
    void deleteByMemberId(Long memberId);
}
