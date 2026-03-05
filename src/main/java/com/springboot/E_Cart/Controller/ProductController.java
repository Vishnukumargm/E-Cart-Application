package com.springboot.E_Cart.Controller;

import com.springboot.E_Cart.Entity.Product;
import com.springboot.E_Cart.Services.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductServices productServices;

    @GetMapping
    public Map<String , Object> getAllProducts(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "5") int size) {

        return  productServices.getAllProducts(page, size);
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productServices.getProductById(id);
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam(required = false) String category , @RequestParam(required = false) Double min, @RequestParam(required = false) Double max, @RequestParam(required = false) String keyword, @RequestParam(required = false) Double ratings) {
        return productServices.searchProduct(category,min,max,keyword,ratings);
    }

}
