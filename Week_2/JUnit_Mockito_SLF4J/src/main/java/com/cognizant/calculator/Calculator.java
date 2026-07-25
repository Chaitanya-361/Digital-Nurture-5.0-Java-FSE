package com.cognizant.calculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Calculator {
    private static final Logger logger = LoggerFactory.getLogger(Calculator.class);
    
    public int add(int a, int b) {
        logger.info("Adding {} and {}", a, b);
        return a + b;
    }
    
    public int divide(int a, int b) {
        if (b == 0) {
            logger.error("Attempted to divide by zero");
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
