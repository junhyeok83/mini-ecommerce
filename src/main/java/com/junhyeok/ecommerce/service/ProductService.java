package com.junhyeok.ecommerce.service;

import com.junhyeok.ecommerce.dto.ProductDto;
import com.junhyeok.ecommerce.entity.Product;
import com.junhyeok.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public ProductDto.Response create(ProductDto.CreateRequest request) {
        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .imageUrl(request.getImageUrl())
                .build();
        return ProductDto.Response.from(productRepository.save(product));
    }

    public List<ProductDto.Response> findAll() {
        return productRepository.findAll().stream()
                .map(ProductDto.Response::from).toList();
    }

    public ProductDto.Response findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다."));
        return ProductDto.Response.from(product);
    }
}
