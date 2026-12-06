/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/08/2026
 * File Name: BeverageDecorator.java
 * Description: Abstract base class for Beverage decorators.
 */

package edu.bu.met.cs665.beverage.decorators;

import edu.bu.met.cs665.beverage.Beverage;

public abstract class BeverageDecorator implements Beverage {
    protected Beverage decoratedBeverage;

    /**
     * Constructor for beverage decorator.
     * @param decoratedBeverage Target beverage to add decoration.
     */
    public BeverageDecorator(Beverage decoratedBeverage) {
        this.decoratedBeverage = decoratedBeverage;
    }

    /**
     * Getter method for decorated beverage.
     * @return The target decorated beverage.
     */
    public Beverage getDecoratedBeverage() {
        return decoratedBeverage;
    }

    /**
     * Beverage getDescription() method. Delegates to decorated beverage.
     * @see edu.bu.met.cs665.beverage.Beverage#getDescription()
     */
    @Override
    public String getDescription() {
        return decoratedBeverage.getDescription();
    }

    /**
     * Beverage getPrice() method. Delegates to decorated beverage.
     * @see edu.bu.met.cs665.beverage.Beverage#getPrice()
     */
    @Override
    public double getPrice() {
        return decoratedBeverage.getPrice();
    }
}
