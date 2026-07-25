package SortingOrders;
import java.util.Arrays;

public class SortingAlgorithms {
    public static void bubbleSort(Order[] orders) {
        int n = orders.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (orders[j].getTotalPrice() > orders[j+1].getTotalPrice()) {
                    Order temp = orders[j];
                    orders[j] = orders[j+1];
                    orders[j+1] = temp;
                }
            }
        }
    }

    public static void quickSort(Order[] orders, int low, int high) {
        if (low < high) {
            int pi = partition(orders, low, high);
            quickSort(orders, low, pi - 1);
            quickSort(orders, pi + 1, high);
        }
    }
    private static int partition(Order[] orders, int low, int high) {
        double pivot = orders[high].getTotalPrice();
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (orders[j].getTotalPrice() <= pivot) {
                i++;
                Order temp = orders[i];
                orders[i] = orders[j];
                orders[j] = temp;
            }
        }
        Order temp = orders[i+1];
        orders[i+1] = orders[high];
        orders[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Order[] orders1 = { new Order("O1", "Alice", 250.0), new Order("O2", "Bob", 150.0), new Order("O3", "Charlie", 300.0) };
        Order[] orders2 = Arrays.copyOf(orders1, orders1.length);
        
        bubbleSort(orders1);
        System.out.println("Bubble Sorted: " + Arrays.toString(orders1));
        
        quickSort(orders2, 0, orders2.length - 1);
        System.out.println("Quick Sorted: " + Arrays.toString(orders2));
    }
}
