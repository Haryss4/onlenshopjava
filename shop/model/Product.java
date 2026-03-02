package model;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private int stock;
    private String category;

    public Product(String productId, String productName, double price, int stock, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getCategory() { return category; }

    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
}