
| CS-665       | Software Design & Patterns |
|--------------|----------------------------|
| Name         | Laya Dang                  |
| Date         | 12/08/2026                 |
| Course       | Fall 2026                  |
| Assignment # | 6                          |

# Assignment Overview

This assignment examines a previous assignment (Assignment 1) to look for areas of improvement and refactoring.

# GitHub Repository Link

[https://github.com/pd03-cs-665/assignment-6](https://github.com/pd03-cs-665/assignment-6)

# Opportunities for Code Improvmenet

1. **Refactor `Beverage.java` from an Abstract Class to an Interface**

The idea of having both coffee and tea share a "beverage" base is better fit for an interface relationship rather than an abstract base class. The shared `Beverage` reference should be defining a contract for what a beverage can do, rather than what it is.

2. **TODO**

TODO

3. **TODO**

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
