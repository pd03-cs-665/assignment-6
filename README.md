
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

# Opportunities for Code Improvement

1. **Refactor `Beverage.java` from an Abstract Class to an Interface**

The idea of having both coffee and tea share a "beverage" base is better fit for an interface relationship rather than an abstract base class. The shared `Beverage` reference should be defining a contract for what a beverage can do, rather than what it is.

TODO

2. **Refactor `milkLevel` and `sugarLevel` into Decorators**

Previously, the base class `Beverage` kept track of milk and sugar levels via private integer variables with getter/setter methods. This did work, as the base class can then add to the final price and update the description, however, this implementation is too coupled to the base class. A better, more maintainble approach is to use the Decorator design pattern.

TODO

3. **Enforce `milkLevel` and `sugarLevel` requirements using Factories**

Previously, enforcements that milk and sugar levels cannot be over 3 lives in the base class `Beverage` setter methods. This did work, however, like point 2, this was too coupled to the base class. An alternative approach to separate this business logic from the base class is to use the Factory design pattern.

TODO

## UML Diagram

### Before

![uml](/uml/before/uml.svg)

### After

TODO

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
