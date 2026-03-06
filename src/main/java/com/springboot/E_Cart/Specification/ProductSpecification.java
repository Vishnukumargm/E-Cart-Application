package com.springboot.E_Cart.Specification;

import com.springboot.E_Cart.Entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> hasCategory(String category) {
        return (root , query, criteriaBuilder) -> category == null ? null : criteriaBuilder.equal(root.get("category"),category);
    }

    public static Specification<Product> priceBetween(Double min , Double max) {
        return (root, query, criteriaBuilder) ->
        {
            if (min == null && max == null) return null;
            if (min == null) return criteriaBuilder.lessThanOrEqualTo(root.get("price"), max);
            if (max == null) return criteriaBuilder.greaterThanOrEqualTo(root.get("price"), min);
            return criteriaBuilder.between(root.get("price"), min, max);
        };
    }

    public static Specification<Product> hasNameOrDescriptionLike(String keyword) {
        return (root, query, criteriaBuilder) ->{
            if(keyword == null || keyword.isEmpty()) return null;
            String searchKeyword = "%" + keyword.toLowerCase() + "%";

            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), searchKeyword),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), searchKeyword)
            );
        };
    }

    public static Specification<Product> ratingGreaterThan(Double ratings) {
        return (root, query, criteriaBuilder) ->{
            if (ratings == null) return null;
            return criteriaBuilder.greaterThanOrEqualTo(root.get("rating"), ratings);
        };
    }


}
