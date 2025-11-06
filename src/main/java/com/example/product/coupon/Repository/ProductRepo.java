package com.example.product.coupon.Repository;

import com.example.product.coupon.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Long> {
}
