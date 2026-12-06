package edu.bu.met.cs665.beverage.decorators.factories;

import edu.bu.met.cs665.beverage.Beverage;
import edu.bu.met.cs665.beverage.decorators.BeverageDecorator;
import edu.bu.met.cs665.beverage.decorators.SugarDecorator;

public class SugarDecoratorFactory implements BeverageDecoratorFactory {

    private static final int MAX_SUGAR_LEVEL = 3;

    /**
     * Creates a SugarDecorator if the maximum sugar level
     * has not been reached.
     *
     * @param beverage Beverage to decorate.
     * @return Beverage decorated with sugar.
     * @throws IllegalStateException if maximum sugar level is reached.
     */
    @Override
    public Beverage createDecorator(Beverage beverage) {
        int sugarCount = countSugarDecorators(beverage);

        if (sugarCount >= MAX_SUGAR_LEVEL) {
            throw new IllegalStateException(
                "Maximum sugar level of " + MAX_SUGAR_LEVEL + " has been reached."
            );
        }

        return new SugarDecorator(beverage);
    }

    /**
     * Helper function to count existing SugarDecorator instances.
     *
     * @param beverage Beverage to inspect.
     * @return Number of sugar decorators.
     */
    private int countSugarDecorators(Beverage beverage) {

        int count = 0;
        while (beverage instanceof BeverageDecorator decorator) {
            if (decorator instanceof SugarDecorator) {
                count++;
            }
            beverage = decorator.getDecoratedBeverage();
        }

        return count;
    }
}
