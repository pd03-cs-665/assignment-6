package edu.bu.met.cs665.beverage;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.junit.Ignore;

import edu.bu.met.cs665.beverage.coffee.Coffee;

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
    @Ignore("TODO decorators")
    public void testGetPriceMilkSuccess() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        // MockCoffeeBeverage.setMilkLevel(3);
        double expectedCost = 1200 + (3*0.5);
        assertEquals(expectedCost, MockCoffeeBeverage.getPrice(), 0.001);
    }

    @Test
    @Ignore("TODO decorators")
    public void testSetMilkLevelSuccess() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        // MockCoffeeBeverage.setMilkLevel(2);
        // assertEquals(2, MockCoffeeBeverage.getMilkLevel());
    }

    @Test(expected=IllegalArgumentException.class)
    @Ignore("TODO decorators")
    public void testSetMilkLevelFail() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        // MockCoffeeBeverage.setMilkLevel(10);
    }

    @Test
    @Ignore("TODO decorators")
    public void testSetSugarLevelSuccess() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        // MockCoffeeBeverage.setSugarLevel(2);
        // assertEquals(2, MockCoffeeBeverage.getSugarLevel());
    }

    @Test(expected=IllegalArgumentException.class)
    @Ignore("TODO decorators")
    public void testSetSugarLevelFail() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        // MockCoffeeBeverage.setSugarLevel(10);
    }

    @Test
    public void testGetDescriptionSuccess() {
        MockCoffeeBeverage MockCoffeeBeverage = new MockCoffeeBeverage();
        assertEquals(MockCoffeeBeverage.getDescription(), "Mock Beverage");
    }
}
