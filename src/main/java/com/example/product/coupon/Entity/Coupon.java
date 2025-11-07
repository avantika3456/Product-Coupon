package com.example.product.coupon.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;

@Entity
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private double discounvalue;
    private LocalDate expirdate;
    private discountType discountType;
    private String category;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getDiscounvalue() {
        return discounvalue;
    }

    public void setDiscounvalue(double discounvalue) {
        this.discounvalue = discounvalue;
    }

    public LocalDate getExpirdate() {
        return expirdate;
    }

    public void setExpirdate(LocalDate expirdate) {
        this.expirdate = expirdate;
    }

    public discountType getDiscountType() {
        return discountType;
    }

    public void setDiscountType(discountType discountType) {
        this.discountType = discountType;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
