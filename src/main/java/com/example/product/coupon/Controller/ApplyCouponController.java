package com.example.product.coupon.Controller;

import com.example.product.coupon.Service.CouponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coupanapply")
public class ApplyCouponController {

    @Autowired
    private CouponService couponService;

    @GetMapping("/apply")
    public Double applyCoupon(@RequestParam Long productId, @RequestParam String CouponCode){
        return couponService.applyCoupon(productId,CouponCode);
    }
}
