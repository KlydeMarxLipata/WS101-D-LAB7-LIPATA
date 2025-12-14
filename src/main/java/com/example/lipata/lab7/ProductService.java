package com.example.lipata.lab7;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
@AllArgsConstructor
public class ProductService {

    private static final List<Product> products = new ArrayList<>();
    private static long productCount = 0;

    static {
            products.add(new Product(++productCount, "ball", 120.05));
            products.add(new Product(++productCount, "tennis rocket", 511.56));
            products.add(new Product(++productCount, "baseball bat", 1225.00));
        }

        public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(long id) {
        Predicate<Product> predicate = product -> product.getId() == id;
        return products.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Resource not found"));
    }

    public Product addProduct(String name, double price) {
        return addProduct(++productCount, name, price);
    }

    public Product addProduct(long id, String name, double price) {
        Product product = new Product(id, name, price);
        products.add(product);
        return product;
    }

    public void deleteProductById(long id) {
        Predicate<Product> predicate = product -> product.getId() == id;
        Product product = products.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Resource not found"));
        products.remove(product);
    }

    public void updateProductById(long id, String name, double price) {
        Predicate<Product> predicate = product -> product.getId() == id;
        Product product = products.stream()
                .filter(predicate)
                .findFirst()
                .map(p -> {
                    p.setName(name.isEmpty() ? p.getName() : name);
                    p.setPrice(price);
                    return p;
                })
                .orElseThrow(() -> new RuntimeException("Resource not found"));
        // Optional: you don't need to delete and add again, since the product is updated in place
    }
}
