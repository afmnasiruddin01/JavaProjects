package OverloadConstructor;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("Nasir Uddin");
        System.out.println(user1.username);
        System.out.println(user1.email);
        System.out.println(user1.age);

        User user2 = new User("Nasir Uddin", "afmnasir@gmail.com");
        System.out.println(user2.username);
        System.out.println(user2.email);
        System.out.println(user2.age);
    }

}
