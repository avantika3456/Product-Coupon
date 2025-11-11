package com.example.product.coupon.Repository;

import com.example.product.coupon.Entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface CouponRepo extends JpaRepository<Coupon,Long> {
   Optional<Coupon> findByCode(String couponCode);

}
