package patterns.strategy;

public class RegularCostStrategy implements CostStrategy {
    @Override
    public double calculate(double basePrice) {return basePrice; //звичайна вартість
    }}