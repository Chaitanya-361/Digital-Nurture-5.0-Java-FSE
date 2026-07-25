package InventoryManagement;

public class Product {
    private String productId;
    private String productName;
    private int quantity;
    private double price;

    public Product(String productId, String productName, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }
    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    @Override
    public String toString() {
        return productId + ": " + productName + " (" + quantity + " @ $" + price + ")";
    }
}
