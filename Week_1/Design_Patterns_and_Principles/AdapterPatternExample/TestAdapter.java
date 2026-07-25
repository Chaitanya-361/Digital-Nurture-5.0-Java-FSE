package AdapterPatternExample;

public class TestAdapter {
    public static void main(String[] args) {
        PaymentProcessor paypal = new PayPalAdapter(new PayPalGateway());
        paypal.processPayment(100.0);
        
        PaymentProcessor stripe = new StripeAdapter(new StripeGateway());
        stripe.processPayment(200.0);
        
        PaymentProcessor square = new SquareAdapter(new SquareGateway());
        square.processPayment(300.0);
    }
}
