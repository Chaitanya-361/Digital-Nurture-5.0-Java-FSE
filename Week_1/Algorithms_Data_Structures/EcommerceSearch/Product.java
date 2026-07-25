package EcommerceSearch;

public class Product implements Comparable<Product> {
    private String productId;
    private String productName;
    private String category;

    public Product(String productId, String productName, String category) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
    }
    public String getProductName() { return productName; }
    
    @Override
    public int compareTo(Product o) {
        return this.productName.compareTo(o.productName);
    }
    @Override
    public String toString() {
        return productName + " (" + category + ")";
    }
}
