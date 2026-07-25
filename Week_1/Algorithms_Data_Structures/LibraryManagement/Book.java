package LibraryManagement;

public class Book implements Comparable<Book> {
    private String bookId;
    private String title;
    private String author;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId; this.title = title; this.author = author;
    }
    public String getTitle() { return title; }
    @Override
    public int compareTo(Book b) { return this.title.compareTo(b.title); }
    @Override
    public String toString() { return title + " by " + author; }
}
