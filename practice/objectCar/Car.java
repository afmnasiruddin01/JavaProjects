
public class Car {
    // attributes
    String make = "Ford";
    String model = "Mustang";
    int year = 2025;
    double price = 58000.99;
    boolean isRunning = false;

    // Methods
    void start() {
        isRunning = true;
        System.out.println("Yous started the car " + model);
    }

    void stop() {
        isRunning = false;
        System.out.println("Yous stopped the car " + model);
    }

    void drive() {
        System.out.println("you drive the " + model);
    }

    void brake() {
        System.out.println("you brake the " + model);
    }

}
