package com.springboot.E_Cart.Seeder;

import com.springboot.E_Cart.Entity.Product;
import com.springboot.E_Cart.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;
    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            List<Product> demoProducts = List.of(
                    new Product(null, "MacBook Air M2", 95000, "Lightweight and powerful for development", "Laptop", 4.8, "Apple Store", 10, List.of("/products/1.MacBook Air M2.jpeg")),
                    new Product(null, "iPhone 15", 79000, "Smooth performance and great video capabilities", "Smartphone", 4.8, "Amazon", 25, List.of("/products/2.iPhone 15.jpeg")),
                    new Product(null, "Sony WH-1000XM5", 29000, "Industry-leading noise cancellation headphones", "Audio", 4.8, "Amazon", 20, List.of("/products/3.Sony WH-1000XM5.jpeg")),
                    new Product(null, "Dell UltraSharp 27 Monitor", 35000, "Crisp 4K display for coding and media", "Monitor", 4.6, "Dell Direct", 8, List.of("/products/4.Dell UltraSharp 27 Monitor.jpeg")),
                    new Product(null, "Samsung Galaxy S24 Ultra", 129000, "Flagship Android with S-Pen and AI features", "Smartphone", 4.9, "Samsung Store", 10, List.of("/products/5.Samsung Galaxy S24 Ultra.jpeg")),
                    new Product(null, "Keychron K2 Keyboard", 9000, "Mechanical keyboard with tactile switches", "Accessories", 4.5, "Keychron India", 12, List.of("/products/6.Keychron K2 Keyboard.jpeg")),
                    new Product(null, "ASUS TUF Gaming F15", 72000, "High performance gaming and heavy multitasking", "Laptop", 4.6, "Flipkart", 8, List.of("/products/7.ASUS TUF Gaming F15.jpeg")),
                    new Product(null, "Apple Watch Series 9", 41900, "Advanced health and fitness tracking", "Smartwatch", 4.7, "Apple Store", 15, List.of("/products/8.Apple Watch Series 9.jpeg")),
                    new Product(null, "iPad Air", 55000, "Great for note-taking and reading documentation", "Tablet", 4.7, "Apple Store", 25, List.of("/products/9.iPad Air.jpeg")),
                    new Product(null, "Logitech MX Master 3S", 8500, "Ergonomic wireless mouse", "Accessories", 4.9, "Flipkart", 20, List.of("/products/10.Logitech MX Master 3S.jpeg")),
                    new Product(null, "Google Pixel 8", 75000, "Incredible still photography and clean OS", "Smartphone", 4.6, "Flipkart", 15, List.of("/products/11.Google Pixel 8.jpeg")),
                    new Product(null, "Lenovo ThinkPad E14", 65000, "Durable business laptop with excellent keyboard", "Laptop", 4.5, "Amazon", 15, List.of("/products/12.Lenovo ThinkPad E14.jpeg")),
                    new Product(null, "JBL Flip 6", 9000, "Portable waterproof Bluetooth speaker", "Audio", 4.5, "Reliance Digital", 40, List.of("/products/13.JBL Flip 6.jpeg")),
                    new Product(null, "Samsung 1TB NVMe SSD", 7500, "High-speed storage for fast boot times", "Components", 4.8, "Amazon", 50, List.of("/products/14.Samsung 1TB NVMe SSD.jpeg")),
                    new Product(null, "Nothing Phone (2)", 45000, "Unique transparent design with Glyph interface", "Smartphone", 4.5, "Flipkart", 22, List.of("/products/15.Nothing Phone (2).jpeg"))
            );

            productRepository.saveAll(demoProducts);

            System.out.println("All products have been saved");
        }else{
            System.out.println("There is already any product with that name");
        }
    }
}
