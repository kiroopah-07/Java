import java.util.ArrayList;

// Shape is abstract: we can never write "new Shape()".
// Reason: a general "shape" has no radius, length or height,
// so its area has no meaningful value.
abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    // No body here. Every child MUST write its own area().
    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;      // pi * r * r
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;               // l * b
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;            // 1/2 * b * h
    }
}

public class Exe {
    public static void main(String[] args) {

        // One collection holds all three kinds (parent type = Shape)
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(7));
        shapes.add(new Rectangle(10, 5));
        shapes.add(new Triangle(12, 9));

        // No instanceof / type checking needed.
        // Java calls the correct area() for each object (polymorphism).
        for (Shape s : shapes) {
            System.out.printf("%s area = %.2f%n", s.name, s.area());
        }

        // Find the largest area
        Shape largest = shapes.get(0);
        for (Shape s : shapes) {
            if (s.area() > largest.area()) {
                largest = s;
            }
        }
        System.out.printf("Largest shape: %s with area %.2f%n",
                          largest.name, largest.area());
    }
}