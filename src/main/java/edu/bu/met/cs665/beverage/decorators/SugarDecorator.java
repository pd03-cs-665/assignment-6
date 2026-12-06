/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: SugarDecorator.java
 * Description: Concrete beverage decorator for adding Sugar.
 */

package edu.bu.met.cs665.beverage.decorators;

import edu.bu.met.cs665.beverage.Beverage;

public class SugarDecorator extends BeverageDecorator {
    private static final double SUGAR_COST = 0.50;
    private static final String SUGAR_DESCRIPTOR = " (with Sugar)";

    /**
     * Constructor for milk decorator. Calls abstract class constructor.
     * @param decoratedBeverage Beverage object to decorate.
     */
    public SugarDecorator(Beverage decoratedBeverage) {
        super(decoratedBeverage);
    }

    /**
     * Get decorated beverage new total price, with milk added.
     * @see edu.bu.met.cs665.beverage.decorators.BeverageDecorator#getDescription()
     */
    @Override
    public String getDescription() {
        String prevDescription = decoratedBeverage.getDescription();

        if (!prevDescription.contains(SUGAR_DESCRIPTOR)) {
            return decoratedBeverage.getDescription() + SUGAR_DESCRIPTOR;
        }

        return decoratedBeverage.getDescription();
    }

    /**
     * Get decorated beverage new total price, with sugar added.
     * @see edu.bu.met.cs665.beverage.decorators.BeverageDecorator#getPrice()
     */
    @Override
    public double getPrice() {
        return decoratedBeverage.getPrice() + SUGAR_COST;
    }
}
