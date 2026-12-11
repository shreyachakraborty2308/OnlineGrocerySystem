
package com.grocery.model;

public class Product {

    private int productId;
    private String name;
    private String category;
    private double price;
    private int stock;
    private String description;

    public Product(int productId, String name, String category,
                   double price, int stock, String description) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.description = description;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getDescription() {
        return description;
    }
}
