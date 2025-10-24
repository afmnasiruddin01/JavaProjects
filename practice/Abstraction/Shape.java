package Abstraction;

public abstract class Shape {
    // can contain abstract method

    abstract double area(); // Abstract method must be implemented by its children...
    // can contain concrete method

    void display() {
        System.out.println("This is shape from concrete method");
    }

}