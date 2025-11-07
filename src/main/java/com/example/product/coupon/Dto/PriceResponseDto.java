package com.example.product.coupon.Dto;

import com.example.product.coupon.Entity.discountType;

public class PriceResponseDto {
    private Long productId;
    private String name;
    private String discountType;
    private String Category;
    private double price;
    private double discount;
    private Chargesdto chargesdto;
    private double finalprice;

    public PriceResponseDto(Long id, String name, discountType discountType, String category, double price, double discount, Chargesdto charges, double finalprice) {
        this.productId = id;
        this.name = name;
        this.discountType = discountType.toString();  // converting enum to string
        this.Category = category;
        this.price = price;
        this.discount = discount;
        this.chargesdto = charges;
        this.finalprice = finalprice;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDiscountType() {
        return discountType;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public Chargesdto getChargesdto() {
        return chargesdto;
    }

    public void setChargesdto(Chargesdto chargesdto) {
        this.chargesdto = chargesdto;
    }

    public double getFinalprice() {
        return finalprice;
    }

    public void setFinalprice(double finalprice) {
        this.finalprice = finalprice;
    }
}
