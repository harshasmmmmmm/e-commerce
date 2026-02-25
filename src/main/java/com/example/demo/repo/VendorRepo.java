package com.example.demo.repo;

import com.example.demo.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendorRepo extends JpaRepository<Vendor, Long> {
    List<Vendor> findByCategoryIgnoreCase(String category);
    List<Vendor> findByVendorNameContainingIgnoreCase(String vendorName);
}