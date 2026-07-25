package EcommerceSearch;
import java.util.Arrays;

public class SearchAlgorithms {
    public static Product linearSearch(Product[] products, String targetName) {
        for(Product p : products) {
            if(p.getProductName().equals(targetName)) return p;
        }
        return null;
    }

    public static Product binarySearch(Product[] products, String targetName) {
        int left = 0, right = products.length - 1;
        while(left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = products[mid].getProductName().compareTo(targetName);
            if(cmp == 0) return products[mid];
            if(cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }

    public static void main(String[] args) {
        Product[] products = {
            new Product("1", "Apple", "Fruit"),
            new Product("2", "Banana", "Fruit"),
            new Product("3", "Carrot", "Vegetable")
        };
        
        System.out.println("Linear Search: " + linearSearch(products, "Banana"));
        
        Arrays.sort(products);
        System.out.println("Binary Search: " + binarySearch(products, "Carrot"));
    }
}
