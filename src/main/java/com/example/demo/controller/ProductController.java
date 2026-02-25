package com.example.demo.controller;

import com.example.demo.dto.ProductResponse;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/view")
    public List<ProductResponse> view() {
        return productService.viewAll();
    }

    @GetMapping("/viewByCategory")
    public List<ProductResponse> viewByCategory(@RequestParam String category) {
        return productService.viewByCategory(category);
    }

    @GetMapping("/viewByProductName")
    public List<ProductResponse> viewByProductName(@RequestParam String productName) {
        return productService.viewByProductName(productName);
    }

    @GetMapping("/viewByVendorName")
    public List<ProductResponse> viewByVendorName(@RequestParam String vendorName) {
        return productService.viewByVendorName(vendorName);
    }
}