package MethodOverriding;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Fish fish = new Fish();

        dog.move(); // Outputs: Woof
        cat.move(); // Outputs: Cat moves stealthily
        fish.move(); // Outputs: fish is swimming
    }
}
