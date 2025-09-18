class Shape {
    public double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    // Original area method (uses instance radius)
    public double area() {
        return Math.PI * radius * radius;
    }

    // Overloaded method (accepts radius as parameter)
    public double area(double radius) {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Original area method (uses instance length and width)
    public double area() {
        return length * width;
    }

    // Overloaded method (accepts length and width as parameters)
    public double area(double length, double width) {
        return length * width;
    }
}

public class Calculatearea {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        System.out.println("Area of Circle (instance method): " + circle.area());
        System.out.println("Area of Circle (overloaded method): " + circle.area(7.0));

        Rectangle rectangle = new Rectangle(4.0, 6.0);
        System.out.println("Area of Rectangle (instance method): " + rectangle.area());
        System.out.println("Area of Rectangle (overloaded method): " + rectangle.area(10.0, 5.0));

        Shape shape1 = new Circle(3.0);
        System.out.println("Area of shape1 (Circle): " + shape1.area());

        Shape shape2 = new Rectangle(7.0, 2.0);
        System.out.println("Area of shape2 (Rectangle): " + shape2.area());
    }
}
