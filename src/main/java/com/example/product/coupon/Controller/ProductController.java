package com.example.product.coupon.Controller;

import com.example.product.coupon.Entity.Product;
import com.example.product.coupon.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductRepo productRepo;

    @PostMapping("/createProduct")
    public Product addproduct(@RequestBody Product product){
        return productRepo.save(product);
    }

    @GetMapping("/getAllproduct")
    public List<Product> getAllProduct(){
        return productRepo.findAll();
    }
}
