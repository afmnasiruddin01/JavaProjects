package Inheritance;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println(dog.isAlive); // true
        System.out.println(cat.isAlive); // true

        dog.eat();
        cat.eat();

        System.out.println(dog.lives); // 1
        System.out.println(cat.lives); // 9
        dog.speak(); // Woof Woof
        cat.speak(); // Meow Meow

    }

}
