package com.example.product.coupon.Service;

import com.example.product.coupon.Entity.Coupon;
import com.example.product.coupon.Entity.Product;
import com.example.product.coupon.Entity.discountType;
import com.example.product.coupon.Repository.CouponRepo;
import com.example.product.coupon.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CouponService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CouponRepo couponRepo;



    public Double applyCoupon(Long productId, String couponCode) {

        System.out.println("Product Id : "+productId);
        System.out.println("Couponcode : "+couponCode);

        Product product=productRepo.findById(productId).orElseThrow(()->new RuntimeException("product not found"));

        Coupon coupon=couponRepo.findByCode(couponCode).orElseThrow(()->new RuntimeException("Invalid Coupon code : "+couponCode));

        if (coupon.getExpirdate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Coupon expired");
        }

        double price = product.getPrice();
        double discount = 0;

        if (coupon.getDiscountType() == discountType.FLAT) {
            discount = coupon.getDiscounvalue();
        } else if (coupon.getDiscountType() == discountType.PERCENTAGE) {
            discount = (price * coupon.getDiscounvalue()) / 100;
        }


        return price-discount;
    }
}
