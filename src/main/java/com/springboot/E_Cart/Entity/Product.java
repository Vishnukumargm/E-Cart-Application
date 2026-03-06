package com.springboot.E_Cart.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Data

//@AllArgsConstructor
@Table(name = "Products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Name must be given")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "price must be given")
    @PositiveOrZero(message = "prive is positive or zero")
    private double price;

    private String description;

    private String category;
    private double rating = 0.0;


    @NotNull(message = "seller must be give")
    private String seller;

    @NotNull(message = "stock feild is required")
    private Integer stock;

    private Integer numOfReviews = 0;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<ProductImage> images;

    public Product(List<ProductImage> images) {
        this.images = images;
    }

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<ProductReview> reviews;

    public Product(Long id, String name, double price, String description,String category, double rating, String seller, Integer stock, List<String> images) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.rating = rating;
        this.seller = seller;
        this.stock = stock;
        this.images = images.stream().map(url -> new ProductImage(url,this)).collect(Collectors.toList());
    }

    public Product() {
        super();
    }


}
