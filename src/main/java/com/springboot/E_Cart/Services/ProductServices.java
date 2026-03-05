package com.springboot.E_Cart.Services;

import com.springboot.E_Cart.Entity.Product;
import com.springboot.E_Cart.Repository.ProductRepository;
import com.springboot.E_Cart.Specification.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductServices {
    @Autowired
    private ProductRepository productRepository;

    public Map<String , Object> getAllProducts(int page, int size) {

        Pageable pageable = PageRequest.of( page ,  size);
        Page<Product> productPage = productRepository.findAll(pageable);
        Map<String , Object> response = new HashMap<>();
        response.put("products", productPage.getContent());
        response.put("totalPages", productPage.getTotalPages());
        response.put("totalElements", productPage.getTotalElements());

        return response;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product Not Found"));
    }

    public List<Product> searchProduct(String category, Double min, Double max, String keyword,Double ratings) {
        Specification<Product> spec = Specification.where(ProductSpecification.hasCategory(category))
                .and(ProductSpecification.priceBetween(min,max))
                .and(ProductSpecification.hasNameOrDescription(keyword))
                .and(ProductSpecification.ratingGreaterThan(ratings));
        return productRepository.findAll(spec);
    }
}
