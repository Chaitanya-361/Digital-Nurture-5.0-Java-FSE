package ObserverPatternExample;

public class TestObserver {
    public static void main(String[] args) {
        StockMarket market = new StockMarket();
        Observer mobile = new MobileApp();
        Observer web = new WebApp();
        
        market.register(mobile);
        market.register(web);
        
        market.setStockPrice(100.50);
        market.setStockPrice(102.75);
    }
}
