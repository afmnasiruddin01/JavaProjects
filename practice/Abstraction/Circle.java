package Abstraction;

public class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    // Abstract method must be implemented by its children...
    @Override
    double area() {
        return Math.PI * radius * radius;
    }

}
