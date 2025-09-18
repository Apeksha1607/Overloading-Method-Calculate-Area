# Shape Area Calculator

This Java program demonstrates **inheritance**, **method overriding**, and **method overloading** by calculating the area of different shapes: **Circle** and **Rectangle**.

## Overview

* **Shape**: Base class with a default `area()` method.
* **Circle**: Subclass of `Shape` that calculates the area of a circle.
* **Rectangle**: Subclass of `Shape` that calculates the area of a rectangle.
* Both subclasses **override** the `area()` method to calculate their specific areas.
* Method **overloading** is demonstrated by adding additional `area()` methods with different parameters in both subclasses.

## Features

* Calculates area using instance variables.
* Calculates area using method parameters (overloaded methods).
* Demonstrates **polymorphism** by referencing subclass objects with a `Shape` type.

## Code Structure

* `Shape.java` — Base class with default area method.
* `Circle.java` — Circle class with radius and overloaded `area` methods.
* `Rectangle.java` — Rectangle class with length and width and overloaded `area` methods.
* `Calculatearea.java` — Contains the `main` method to create objects and display areas.

## How to Run

1. Clone or download the repository.
2. Compile the Java files:

   ```bash
   javac Calculatearea.java
   ```
3. Run the program:

   ```bash
   java Calculatearea
   ```

## Sample Output

```
Area of Circle (instance method): 78.53981633974483
Area of Circle (overloaded method): 153.93804002589985
Area of Rectangle (instance method): 24.0
Area of Rectangle (overloaded method): 50.0
Area of shape1 (Circle): 28.274333882308138
Area of shape2 (Rectangle): 14.0
```

