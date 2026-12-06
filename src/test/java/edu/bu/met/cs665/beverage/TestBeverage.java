package edu.bu.met.cs665.beverage;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import edu.bu.met.cs665.beverage.coffee.Coffee;
import edu.bu.met.cs665.beverage.decorators.MilkDecorator;
import edu.bu.met.cs665.beverage.decorators.SugarDecorator;
import edu.bu.met.cs665.beverage.decorators.factories.BeverageDecoratorFactory;
import edu.bu.met.cs665.beverage.decorators.factories.MilkDecoratorFactory;
import edu.bu.met.cs665.beverage.decorators.factories.SugarDecoratorFactory;

public class TestBeverage {
    public TestBeverage() {};

    private static class MockCoffeeBeverage extends Coffee {
        public String getDescription() {
            return "Mock Beverage";
        }

        public double getPrice() {
            return 1200;
        }
    };

    @Test
    public void testgetPriceBaseSuccess() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        double expectedCost = 1200;
        assertEquals(expectedCost, MockCoffeeBeverage.getPrice(), 0.001);
    }

    @Test
    public void testGetDescriptionBaseSuccess() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        assertEquals(MockCoffeeBeverage.getDescription(), "Mock Beverage");
    }

    @Test
    public void testAddMilkDecoratorSuccess() {
        Beverage MockCoffeeBeverage = new MockCoffeeBeverage();
        int milkLevel = 3;
        for (int m = 0; m < milkLevel; m++) {
            MockCoffeeBeverage = new MilkDecorator(MockCoffeeBeverage);
        }
        double expectedCost = 1200 + (3*0.5);
        assertEquals(expectedCost, MockCoffeeBeverage.getPrice(), 0.001);
        assertEquals(MockCoffeeBeverage.getDescription(), "Mock Beverage (with Milk)");
    }

    @Test
    public void testAddMilkDecoratorViaFactorySuccess() {
        BeverageDecoratorFactory milkFactory = new MilkDecoratorFactory();
        Beverage MockCoffeeBeverage = new MockCoffeeBeverage();
        int milkLevel = 3;
        for (int m = 0; m < milkLevel; m++) {
            MockCoffeeBeverage = milkFactory.createDecorator(MockCoffeeBeverage);
        }
        double expectedCost = 1200 + (3*0.5);
        assertEquals(expectedCost, MockCoffeeBeverage.getPrice(), 0.001);
        assertEquals(MockCoffeeBeverage.getDescription(), "Mock Beverage (with Milk)");
    }

    @Test(expected=IllegalStateException.class)
    public void testAddMilkViaFactoryFail() {
        BeverageDecoratorFactory milkFactory = new MilkDecoratorFactory();
        Beverage MockCoffeeBeverage = new MockCoffeeBeverage();

        // Can add up to 3 milk decorators
        MockCoffeeBeverage = milkFactory.createDecorator(MockCoffeeBeverage);
        MockCoffeeBeverage = milkFactory.createDecorator(MockCoffeeBeverage);
        MockCoffeeBeverage = milkFactory.createDecorator(MockCoffeeBeverage);

        // This should throw an exception
        MockCoffeeBeverage = milkFactory.createDecorator(MockCoffeeBeverage);
    }

    @Test
    public void testAddSugarDecoratorSuccess() {
        Beverage MockCoffeeBeverage = new MockCoffeeBeverage();
        int sugarLevel = 3;
        for (int m = 0; m < sugarLevel; m++) {
            MockCoffeeBeverage = new SugarDecorator(MockCoffeeBeverage);
        }
        double expectedCost = 1200 + (3*0.5);
        assertEquals(expectedCost, MockCoffeeBeverage.getPrice(), 0.001);
        assertEquals(MockCoffeeBeverage.getDescription(), "Mock Beverage (with Sugar)");
    }

    @Test
    public void testAddSugarDecoratorViaFactorySuccess() {
        BeverageDecoratorFactory sugarFactory = new SugarDecoratorFactory();
        Beverage MockCoffeeBeverage = new MockCoffeeBeverage();
        int sugarLevel = 3;
        for (int m = 0; m < sugarLevel; m++) {
            MockCoffeeBeverage = sugarFactory.createDecorator(MockCoffeeBeverage);
        }
        double expectedCost = 1200 + (3*0.5);
        assertEquals(expectedCost, MockCoffeeBeverage.getPrice(), 0.001);
        assertEquals(MockCoffeeBeverage.getDescription(), "Mock Beverage (with Sugar)");
    }

    @Test(expected=IllegalStateException.class)
    public void testAddSugarViaFactoryFail() {
        BeverageDecoratorFactory sugarFactory = new SugarDecoratorFactory();
        Beverage MockCoffeeBeverage = new MockCoffeeBeverage();

        // Can add up to 3 sugar decorators
        MockCoffeeBeverage = sugarFactory.createDecorator(MockCoffeeBeverage);
        MockCoffeeBeverage = sugarFactory.createDecorator(MockCoffeeBeverage);
        MockCoffeeBeverage = sugarFactory.createDecorator(MockCoffeeBeverage);

        // This should throw an exception
        MockCoffeeBeverage = sugarFactory.createDecorator(MockCoffeeBeverage);
    }

}
