
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Laya Dang                  |
| Date         | 12/08/2026                 |
| Course       | Fall 2026                  |
| Assignment # | 6                          |

# Assignment Overview

This assignment examines a previous assignment ([Assignment 1](https://github.com/pd03-cs-665/assignment-1)) to look for areas of improvement and refactoring.

# GitHub Repository Link

[https://github.com/pd03-cs-665/assignment-6](https://github.com/pd03-cs-665/assignment-6)

# Existing Business Logic

Before refactoring, we need to make sure that the existing functionality and business logic does not change. This is already enforced by the unit tests. The original requirements are:

1. Client is able to select from a beverage vending machine that contains different types of coffees and teas,
2. Client is able to add milk and sugar, with a maximum level of 3 for each add-on,
3. Client is informed with final price (base cost of product and add-on costs) and product description.

# Opportunities for Code Improvement

1. **Refactor `Beverage.java` from an Abstract Class to an Interface**

The idea of having both coffee and tea share a "beverage" type is better fit for an interface relationship rather than an abstract base class. The shared `Beverage` reference should be defining a contract for what a beverage can do, meaning it does not need shared states and hierarchies. This change allows for more decoupling and flexibility In general, inheritance should be a last resort.

Previously:

```java
public abstract class Beverage {
    private double cost;
    public abstract String getDescription();
    // Cost getters + setters...
    // Milk and sugar level variables and getters + setters...
}
```

Now:

```java
public interface Beverage {
    public String getDescription();
    public double getPrice();
}
```

This new interface is much simplier, and hands off the price and milk/sugar level logic to the concrete implementations.

However, I decided that `Coffee` and `Tea` base classes should still be abstract base classes. The concrete implementations for coffee and tea (ex. `BlackTea` and `Latte`) is still an "is-a" relationship and should be strictly enforced. We still want shared functionalities between the `Coffee` and `Tea` abstraction and its concrete implementations.

2. **Refactor `milkLevel` and `sugarLevel` into Decorators**

Previously, the base class `Beverage` kept track of milk and sugar levels via private integer variables with getter/setter methods. This approach did work, as the base class can then infer to the final price and update the description in the getters and setters. However, this implementation is too coupled to the base class. If we want to update the business logic around these beverage add-ons in the future, we will have to update this shared interface.

A better, more maintainble approach is to use the Decorator design pattern.

Previously, the client code to add milk/sugar is:

```java
Americano americano = new Americano();
americano.setMilkLevel(1);
americano.setSugarLevel(2);
```

Using decorators, the client can instead:

```java
Beverage americano = new Americano();
americano = new MilkDecorator(americano);
americano = new SugarDecorator(americano);
```
Either cases, the base class is not changed and no new subclasses are created. In this instance, the main benefits of the Decorator pattern is to assign extra duties to a specific object without including them in an entire object class.

The logic for milk and sugar (i.e. calculating cost) is now encapsulated and manages its own cost/description logic. Each decorator adds its own logic, without concern of what existing decorators are doing. Futher, more decorators can be easily added by extending `BeverageDecorator` without having to update the `Beverage` itself or any other existing classes.


3. **Enforce `milkLevel` and `sugarLevel` requirements using Factories**

Previously, enforcements that milk and sugar levels cannot be over 3 lives in the base class `Beverage` setter methods. This did work -- however, like point 2, this was too coupled to the base class. An alternative approach to separate this business logic from the base class is to use the Factory design pattern on the decorators themselves.

Previously:

```java
public abstract class Beverage {
    private int milkLevel;
    public void setMilkLevel(int milkLevel) {
            if (milkLevel < 0 || milkLevel > 3) {
                throw new IllegalArgumentException("milkLevel needs to be between 0-3");
            }
            this.milkLevel = milkLevel;
        }
}
```

Now, this enforcement lives in the `MilkDecoratorFactory` level:

```java
public class MilkDecoratorFactory implements BeverageDecoratorFactory {
    private static final int MAX_MILK_LEVEL = 3;

    @Override
    public Beverage createDecorator(Beverage beverage) {
        // uses a helper method
        int milkCount = countMilkDecorators(beverage);

        if (milkCount >= MAX_MILK_LEVEL) {
            throw new IllegalStateException(
                "Maximum milk level of " + MAX_MILK_LEVEL + " has been reached."
            );
        }

        return new MilkDecorator(beverage);
    }
}
```

In the client code, we would add milk using the factory:

```java
BeverageDecoratorFactory milkFactory = new MilkDecoratorFactory();
Beverage americano = new Americano();
americano = milkFactory.createDecorator(americano);
```

This change decouples the business logic for milk/sugar level enforcements away from shared beverage logic *and* from the decorator itself. The factories are responsible for determining whether a decorator can be created, while the decorators themselves are responsible for adding their respective functionality to the beverage.

If we wish to change this business logic in the future, such as adding additional checks before adding milk/sugar, we are able to udpate the factory without having to modify existing decorators.

## UML Diagram

### Before

![uml-before](/uml/before/uml.svg)

### After

![uml-after](/uml/after/uml.svg)

# Getting Started

To start the beverage vending machine, run

```bash
make start
```

This will start a simple command-line interface that will prompt for drink choices and customization! Enjoy!

# Maven Commands

We'll use Apache Maven to compile and run this project.

## Compile

```bash
mvn clean compile
```

## JUnit Tests

```bash
mvn clean test
```

## Spotbugs 

```bash
mvn spotbugs:gui 
```

## Checkstyle 

```bash
mvn checkstyle:checkstyle
```
