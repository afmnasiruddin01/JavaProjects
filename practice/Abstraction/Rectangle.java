package Abstraction;

public class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Abstract method must be implemented by its children...
    @Override
    double area() {
        return length * width;
    }
}
