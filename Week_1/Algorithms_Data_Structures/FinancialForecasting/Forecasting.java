package FinancialForecasting;

public class Forecasting {
    public static double predictFutureValue(double currentValue, double growthRate, int years) {
        if(years == 0) return currentValue;
        return predictFutureValue(currentValue * (1 + growthRate), growthRate, years - 1);
    }

    public static void main(String[] args) {
        double current = 1000.0;
        double rate = 0.05; // 5% growth
        int years = 10;
        System.out.println("Future Value after " + years + " years: $" 
            + String.format("%.2f", predictFutureValue(current, rate, years)));
    }
}
