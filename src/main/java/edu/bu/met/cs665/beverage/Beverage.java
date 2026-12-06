/**
 * Name: Laya Dang
 * Course: CS-665 Software Designs & Patterns
 * Date: 10/06/2026
 * File Name: Beverage.java
 * Description: This is an abstract class for methods and attributes of a Beverage.
 */

package edu.bu.met.cs665.beverage;

public interface Beverage {

    /**
     * Get string representation of beverage.
     * @return Beverage description.
     */
    public String getDescription();

    /**
     * Get beverage total price.
     * @return Beverage price.
     */
    public double getPrice();
}
