package model;

public class Product {
    private String name;
    private double price;
    private int quantity;
    private String imagePath;
    private String description;

    public Product(String name, double price, int quantity, String imagePath, String description) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.imagePath = imagePath;
        this.description = description;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public String getImagePath() { return imagePath; }
    public String getDescription() { return description; }
}
