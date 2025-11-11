package com.example.product.coupon.Controller;

import com.example.product.coupon.Entity.Coupon;
import com.example.product.coupon.Entity.Product;
import com.example.product.coupon.Repository.CouponRepo;
import com.example.product.coupon.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Coupon")
public class CouponController {
    @Autowired
    private CouponRepo couponRepo;

    @Autowired
    private ProductRepo productRepo;

    @PostMapping("/createcoupon/{productid}")
    public Coupon addCoupon(@RequestBody Coupon coupon,@PathVariable Long productid){
        Product product = productRepo.findById(productid)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productid));

        coupon.setProduct(product);

        return couponRepo.save(coupon);
    }


    @GetMapping("/getAllCoupon")
    public List<Coupon> GetAllCoupon(){
        return couponRepo.findAll();
    }
}
