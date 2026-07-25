package InventoryManagement;
import java.util.HashMap;

public class InventorySystem {
    private HashMap<String, Product> inventory = new HashMap<>();

    public void addProduct(Product p) {
        inventory.put(p.getProductId(), p);
    }
    public void updateProduct(Product p) {
        if(inventory.containsKey(p.getProductId())) {
            inventory.put(p.getProductId(), p);
        }
    }
    public void deleteProduct(String productId) {
        inventory.remove(productId);
    }
    public void displayProducts() {
        for(Product p : inventory.values()) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        InventorySystem system = new InventorySystem();
        system.addProduct(new Product("P01", "Laptop", 10, 999.99));
        system.addProduct(new Product("P02", "Mouse", 50, 19.99));
        
        System.out.println("Inventory:");
        system.displayProducts();
        
        system.updateProduct(new Product("P01", "Laptop", 8, 950.00));
        System.out.println("\nAfter update:");
        system.displayProducts();
    }
}
