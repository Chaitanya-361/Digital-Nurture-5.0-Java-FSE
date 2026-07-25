package ProxyPatternExample;

public class TestProxy {
    public static void main(String[] args) {
        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");
        
        image1.display(); // Loads from disk
        image1.display(); // Does not load from disk
        
        image2.display();
    }
}
