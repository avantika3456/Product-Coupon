package com.example.product.coupon.Controller;

import com.example.product.coupon.Entity.Coupon;
import com.example.product.coupon.Repository.CouponRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Coupon")
public class CouponController {
    @Autowired
    private CouponRepo couponRepo;

    @PostMapping("/createcoupon")
    public Coupon addCoupon(@RequestBody Coupon coupon){
        return couponRepo.save(coupon);
    }

    @GetMapping("/getAllCoupon")
    public List<Coupon> GetAllCoupon(){
        return couponRepo.findAll();
    }
}
