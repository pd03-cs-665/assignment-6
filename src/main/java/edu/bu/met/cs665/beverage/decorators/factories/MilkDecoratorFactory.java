package edu.bu.met.cs665.beverage.decorators.factories;

import edu.bu.met.cs665.beverage.Beverage;
import edu.bu.met.cs665.beverage.decorators.BeverageDecorator;
import edu.bu.met.cs665.beverage.decorators.MilkDecorator;

public class MilkDecoratorFactory implements BeverageDecoratorFactory {

    private static final int MAX_MILK_LEVEL = 3;

    /**
     * Creates a MilkDecorator if the maximum milk level
     * has not been reached.
     *
     * @param beverage Beverage to decorate.
     * @return Beverage decorated with milk.
     * @throws IllegalStateException if maximum milk level is reached.
     */
    @Override
    public Beverage createDecorator(Beverage beverage) {
        int milkCount = countMilkDecorators(beverage);

        if (milkCount >= MAX_MILK_LEVEL) {
            throw new IllegalStateException(
                "Maximum milk level of " + MAX_MILK_LEVEL + " has been reached."
            );
        }

        return new MilkDecorator(beverage);
    }

    /**
     * Helper function to count existing MilkDecorator instances.
     *
     * @param beverage Beverage to inspect.
     * @return Number of milk decorators.
     */
    private int countMilkDecorators(Beverage beverage) {

        int count = 0;
        while (beverage instanceof BeverageDecorator decorator) {
            if (decorator instanceof MilkDecorator) {
                count++;
            }
            beverage = decorator.getDecoratedBeverage();
        }

        return count;
    }
}
