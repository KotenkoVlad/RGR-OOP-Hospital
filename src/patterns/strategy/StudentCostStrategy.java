package patterns.strategy;

public class StudentCostStrategy implements CostStrategy {
    @Override
    public double calculate(double basePrice) {
        return basePrice * 0.5; // Знижка 50%
    }}
