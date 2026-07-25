package AdapterPatternExample;

public class SquareAdapter implements PaymentProcessor {
    private SquareGateway gateway;
    public SquareAdapter(SquareGateway gateway) { this.gateway = gateway; }
    @Override
    public void processPayment(double amount) { gateway.pay(amount); }
}
