package com.example.demo.service;

import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.Product;
import com.example.demo.repo.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepo;

    private ProductResponse map(Product p) {
        return ProductResponse.builder()
                .productId(p.getProductId())
                .productName(p.getProductName())
                .description(p.getDescription())
                .price(p.getPrice())
                .vendorId(p.getVendor().getVendorId())
                .vendorName(p.getVendor().getVendorName())
                .category(p.getVendor().getCategory())
                .build();
    }

    public List<ProductResponse> viewAll() {
        return productRepo.findAll().stream().map(this::map).toList();
    }

    public List<ProductResponse> viewByCategory(String category) {
        return productRepo.findByVendor_CategoryIgnoreCase(category).stream().map(this::map).toList();
    }

    public List<ProductResponse> viewByProductName(String name) {
        return productRepo.findByProductNameContainingIgnoreCase(name).stream().map(this::map).toList();
    }

    public List<ProductResponse> viewByVendorName(String vendorName) {
        return productRepo.findByVendor_VendorNameContainingIgnoreCase(vendorName).stream().map(this::map).toList();
    }
}