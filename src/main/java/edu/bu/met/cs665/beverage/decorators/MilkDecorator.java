/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: MilkDecorator.java
 * Description: Concrete beverage decorator for adding Milk.
 */

package edu.bu.met.cs665.beverage.decorators;

import edu.bu.met.cs665.beverage.Beverage;

public class MilkDecorator extends BeverageDecorator {
    private static final double MILK_COST = 0.50;
    private static final String MILK_DESCRIPTOR = " (with Milk)";

    /**
     * Constructor for milk decorator. Calls abstract class constructor.
     * @param decoratedBeverage Beverage object to decorate.
     */
    public MilkDecorator(Beverage decoratedBeverage) {
        super(decoratedBeverage);
    }

    /**
     * Get decorated beverage new description, with milk added.
     * @see edu.bu.met.cs665.beverage.decorators.BeverageDecorator#getDescription()
     */
    @Override
    public String getDescription() {
        String prevDescription = decoratedBeverage.getDescription();

        if (!prevDescription.contains(MILK_DESCRIPTOR)) {
            return decoratedBeverage.getDescription() + MILK_DESCRIPTOR;
        }

        return decoratedBeverage.getDescription();
    }

    /**
     * Get decorated beverage new total price, with milk included.
     * @see edu.bu.met.cs665.beverage.decorators.BeverageDecorator#getPrice()
     */
    @Override
    public double getPrice() {
        return decoratedBeverage.getPrice() + MILK_COST;
    }
}
