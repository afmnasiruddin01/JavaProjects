package GetterSetter;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Charger", "Red", 55000);
        System.out.println("Model: " + car.getModel());
        System.out.println("Color: " + car.getColor());
        System.out.println("Price: " + car.getPrice());

        car.setModel("Mustang");
        car.setColor("Blue");
        car.setPrice(60000);
        System.out.println("Updated Model: " + car.getModel());
        System.out.println("Updated Color: " + car.getColor());
        System.out.println("Updated Price: " + car.getPrice());
    }
}
