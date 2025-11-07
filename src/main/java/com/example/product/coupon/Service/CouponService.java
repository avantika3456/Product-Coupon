package com.example.product.coupon.Service;

import com.example.product.coupon.Dto.Chargesdto;
import com.example.product.coupon.Dto.PriceResponseDto;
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



    public PriceResponseDto applyCoupon(Long productId, String couponCode) {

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
        double priceAftercoupon= price-discount;

        double categoryDiscount=0,gst=0,delivery=0;
        switch(coupon.getCategory()){
            case "Electronic":
                categoryDiscount=0.15* priceAftercoupon;
                gst=0.18*(priceAftercoupon-categoryDiscount);
                delivery=350;
                break;

            case "Clothing":
                categoryDiscount=0.40*priceAftercoupon;
                gst=0.12*(priceAftercoupon-categoryDiscount);
                delivery=0;
                break;

            case "Home Appliances":
                categoryDiscount=0.22*priceAftercoupon;
                gst=0.24*(priceAftercoupon-categoryDiscount);
                delivery=800;
                break;

            case "Furniture":
                categoryDiscount=0.10*priceAftercoupon;
                gst=0.18*(priceAftercoupon-categoryDiscount);
                delivery=300;
                break;
        }

        double finalprice=(priceAftercoupon-categoryDiscount)+gst+delivery;

        Chargesdto charges=new Chargesdto(gst, delivery);

        return new PriceResponseDto(
                product.getId(),
                product.getName(),
                coupon.getDiscountType(),
                coupon.getCategory(),
                price,
                discount,
                charges,
                finalprice

        );
    }
}
