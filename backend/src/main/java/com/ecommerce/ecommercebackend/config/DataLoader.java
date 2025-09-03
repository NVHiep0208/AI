package com.ecommerce.ecommercebackend.config;

import com.ecommerce.ecommercebackend.entity.Product;
import com.ecommerce.ecommercebackend.entity.User;
import com.ecommerce.ecommercebackend.repository.ProductRepository;
import com.ecommerce.ecommercebackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Load sample users
        loadUsers();
        
        // Load sample products
        loadProducts();
    }
    
    private void loadUsers() {
        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setUsername("admin");
            user1.setEmail("admin@example.com");
            user1.setPassword(passwordEncoder.encode("password123"));
            
            User user2 = new User();
            user2.setUsername("user");
            user2.setEmail("user@example.com");
            user2.setPassword(passwordEncoder.encode("password123"));
            
            userRepository.saveAll(Arrays.asList(user1, user2));
            System.out.println("Sample users loaded successfully!");
        }
    }
    
    private void loadProducts() {
        if (productRepository.count() == 0) {
            Product product1 = new Product(
                "Wireless Bluetooth Headphones",
                "High-quality wireless headphones with noise cancellation",
                new BigDecimal("89.99"),
                "electronics",
                "https://via.placeholder.com/300x200/4F46E5/FFFFFF?text=Headphones",
                50
            );
            
            Product product2 = new Product(
                "Smart Fitness Watch",
                "Track your fitness goals with this advanced smartwatch",
                new BigDecimal("199.99"),
                "electronics",
                "https://via.placeholder.com/300x200/10B981/FFFFFF?text=Smart+Watch",
                30
            );
            
            Product product3 = new Product(
                "Organic Cotton T-Shirt",
                "Comfortable and eco-friendly cotton t-shirt",
                new BigDecimal("29.99"),
                "clothing",
                "https://via.placeholder.com/300x200/F59E0B/FFFFFF?text=T-Shirt",
                100
            );
            
            Product product4 = new Product(
                "Stainless Steel Water Bottle",
                "Keep your drinks cold for hours with this insulated bottle",
                new BigDecimal("24.99"),
                "home",
                "https://via.placeholder.com/300x200/EF4444/FFFFFF?text=Water+Bottle",
                75
            );
            
            Product product5 = new Product(
                "Wireless Charging Pad",
                "Fast wireless charging for all compatible devices",
                new BigDecimal("49.99"),
                "electronics",
                "https://via.placeholder.com/300x200/8B5CF6/FFFFFF?text=Charging+Pad",
                40
            );
            
            Product product6 = new Product(
                "Yoga Mat",
                "Premium non-slip yoga mat for your practice",
                new BigDecimal("34.99"),
                "fitness",
                "https://via.placeholder.com/300x200/06B6D4/FFFFFF?text=Yoga+Mat",
                60
            );
            
            productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5, product6));
            System.out.println("Sample products loaded successfully!");
        }
    }
}
