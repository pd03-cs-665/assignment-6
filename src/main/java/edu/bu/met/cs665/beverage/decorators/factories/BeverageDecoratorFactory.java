package edu.bu.met.cs665.beverage.decorators.factories;

import edu.bu.met.cs665.beverage.Beverage;

public interface BeverageDecoratorFactory {

    /**
     * Creates a decorator around an existing beverage.
     * @param beverage Beverage to decorate.
     * @return Decorated beverage.
     */
    Beverage createDecorator(Beverage beverage);
}
