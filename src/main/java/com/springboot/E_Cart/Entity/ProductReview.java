package com.springboot.E_Cart.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;


@Entity
@Data
public class ProductReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Min(value = 1)
    @Max(value = 5)
    private Integer rating;

    private String comment;


    public ProductReview(Long id, Integer rating, String comment) {
        super();
        Id = id;
        this.rating = rating;
        this.comment = comment;
    }

    @ManyToOne()
    @JoinColumn(name = "product_id")
    private Product product;

}
