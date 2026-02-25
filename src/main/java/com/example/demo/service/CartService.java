package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final CartItemRepo cartItemRepo;

    private Customer getCustomer(String email) {
        return customerRepo.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<CartItem> getMyCart(String email) {
        Customer c = getCustomer(email);
        return cartItemRepo.findByCustomer(c);
    }

    public CartItem add(String email, CartAddRequest req) {
        Customer c = getCustomer(email);
        Product p = productRepo.findById(req.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return cartItemRepo.findByCustomerAndProduct(c, p)
                .map(existing -> {
                    existing.setQuantity(existing.getQuantity() + req.getQuantity());
                    return cartItemRepo.save(existing);
                })
                .orElseGet(() -> cartItemRepo.save(
                        CartItem.builder()
                                .customer(c)
                                .product(p)
                                .quantity(req.getQuantity())
                                .build()
                ));
    }

    public CartItem update(String email, CartUpdateRequest req) {
        Customer c = getCustomer(email);
        Product p = productRepo.findById(req.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = cartItemRepo.findByCustomerAndProduct(c, p)
                .orElseThrow(() -> new RuntimeException("Item not in cart"));
        item.setQuantity(req.getQuantity());
        return cartItemRepo.save(item);
    }
    @Transactional
    public String remove(String email, CartRemoveRequest req) {
        Customer c = getCustomer(email);
        Product p = productRepo.findById(req.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        cartItemRepo.deleteByCustomerAndProduct(c, p);
        return "Removed";
    }
}