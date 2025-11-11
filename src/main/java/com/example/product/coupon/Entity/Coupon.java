package com.example.product.coupon.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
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

@ManyToOne
@JsonIgnore
@JoinColumn(name = "product_id")
private Product product;

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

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
