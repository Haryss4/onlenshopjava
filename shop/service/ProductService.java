package service;

import model.Product;
import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added!");
    }

    public Product findById(String id) {
        for (Product p : products) {
            if (p.getProductId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public void addStock(String id, int amount) {
        Product p = findById(id);
        if (p != null) {
            p.setStock(p.getStock() + amount);
            System.out.println("Stock updated.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void sellProduct(String id, int qty) {
        Product p = findById(id);
        if (p != null) {
            if (qty <= p.getStock()) {
                p.setStock(p.getStock() - qty);
                System.out.println("Product sold.");
            } else {
                System.out.println("Not enough stock.");
            }
        } else {
            System.out.println("Product not found.");
        }
    }

    public void applyDiscount(String id, double percent) {
        Product p = findById(id);
        if (p != null) {
            double newPrice = p.getPrice() - (p.getPrice() * percent / 100);
            p.setPrice(newPrice);
            System.out.println("Discount applied.");
        } else {
            System.out.println("Product not found.");
        }
    }

    public void displayAll() {
        if (products.isEmpty()) {
            System.out.println("No products.");
            return;
        }

        for (Product p : products) {
            System.out.println("ID: " + p.getProductId());
            System.out.println("Name: " + p.getProductName());
            System.out.println("Price: $" + p.getPrice());
            System.out.println("Stock: " + p.getStock());
            System.out.println("Category: " + p.getCategory());
            System.out.println("----------------");
        }
    }
}