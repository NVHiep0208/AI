-- eCommerce Database Setup Script
-- Run this script in PostgreSQL to create the database and sample data

-- Create database (run this as superuser)
-- CREATE DATABASE ecommerce_db;

-- Connect to the ecommerce_db database
-- \c ecommerce_db;

-- The application will automatically create tables using JPA/Hibernate
-- Sample data will be loaded automatically via DataLoader.java

-- If you want to manually create tables, you can use these commands:

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Products table
CREATE TABLE IF NOT EXISTS products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    category VARCHAR(100),
    image_url VARCHAR(500),
    stock_quantity INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample users (passwords are BCrypt hashed)
INSERT INTO users (username, email, password) VALUES
('admin', 'admin@ecommerce.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa'), -- password123
('user', 'user@ecommerce.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa')  -- password123
ON CONFLICT (username) DO NOTHING;

-- Insert sample products
INSERT INTO products (name, description, price, category, image_url, stock_quantity) VALUES
('Wireless Bluetooth Headphones', 'High-quality wireless headphones with noise cancellation', 89.99, 'electronics', 'https://via.placeholder.com/300x200/4F46E5/FFFFFF?text=Headphones', 50),
('Smart Fitness Watch', 'Track your fitness goals with this advanced smartwatch', 199.99, 'electronics', 'https://via.placeholder.com/300x200/10B981/FFFFFF?text=Smart+Watch', 30),
('Organic Cotton T-Shirt', 'Comfortable and eco-friendly cotton t-shirt', 29.99, 'clothing', 'https://via.placeholder.com/300x200/F59E0B/FFFFFF?text=T-Shirt', 100),
('Stainless Steel Water Bottle', 'Keep your drinks cold for hours with this insulated bottle', 24.99, 'home', 'https://via.placeholder.com/300x200/EF4444/FFFFFF?text=Water+Bottle', 75),
('Wireless Charging Pad', 'Fast wireless charging for all compatible devices', 49.99, 'electronics', 'https://via.placeholder.com/300x200/8B5CF6/FFFFFF?text=Charging+Pad', 40),
('Yoga Mat', 'Premium non-slip yoga mat for your practice', 34.99, 'fitness', 'https://via.placeholder.com/300x200/06B6D4/FFFFFF?text=Yoga+Mat', 60)
ON CONFLICT (id) DO NOTHING;

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_users_username ON users(username);
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_products_category ON products(category);
CREATE INDEX IF NOT EXISTS idx_products_name ON products(name);
