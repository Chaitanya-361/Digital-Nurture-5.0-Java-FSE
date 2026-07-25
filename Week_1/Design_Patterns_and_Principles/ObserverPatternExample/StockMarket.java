package ObserverPatternExample;
import java.util.List;
import java.util.ArrayList;

public class StockMarket implements Stock {
    private List<Observer> observers = new ArrayList<>();
    private double stockPrice;
    
    public void setStockPrice(double price) {
        this.stockPrice = price;
        notifyObservers();
    }
    
    @Override
    public void register(Observer o) { observers.add(o); }
    @Override
    public void deregister(Observer o) { observers.remove(o); }
    @Override
    public void notifyObservers() {
        for(Observer o : observers) { o.update(stockPrice); }
    }
}
