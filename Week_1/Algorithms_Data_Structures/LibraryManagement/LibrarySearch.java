package LibraryManagement;
import java.util.Arrays;

public class LibrarySearch {
    public static Book linearSearch(Book[] books, String title) {
        for(Book b : books) {
            if(b.getTitle().equals(title)) return b;
        }
        return null;
    }
    public static Book binarySearch(Book[] books, String title) {
        int l = 0, r = books.length - 1;
        while(l <= r) {
            int mid = l + (r - l) / 2;
            int cmp = books[mid].getTitle().compareTo(title);
            if(cmp == 0) return books[mid];
            if(cmp < 0) l = mid + 1;
            else r = mid - 1;
        }
        return null;
    }

    public static void main(String[] args) {
        Book[] books = {
            new Book("B1", "1984", "George Orwell"),
            new Book("B2", "The Hobbit", "J.R.R. Tolkien"),
            new Book("B3", "Dune", "Frank Herbert")
        };
        
        System.out.println("Linear Search: " + linearSearch(books, "Dune"));
        
        Arrays.sort(books);
        System.out.println("Binary Search: " + binarySearch(books, "1984"));
    }
}
