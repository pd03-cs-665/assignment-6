/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 10/06/2026
 * File Name: Macchiato.java
 * Description: This is a class for methods and attributes of a Macchiato.
 */

package edu.bu.met.cs665.beverage.coffee;

public class Macchiato extends Coffee {
    /**
     * Gets Macchiato string representation.
     * @see edu.bu.met.cs665.beverage.Beverage#getDescription()
     */
    @Override
    public String getDescription() {
        return "Macchiato";
    }

    /**
     * Gets Americano cost.
     * @see edu.bu.met.cs665.beverage.Beverage#getPrice()
     */
    @Override
    public double getPrice() {
        return 2.50;
    }
}
