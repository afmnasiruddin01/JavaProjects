import java.util.Arrays;

public class Arraywork {
    public static void main(String[] args) {
        String[] fruits = { "apple", "Orange", "Banana", "Coconut " };
        fruits[1] = "pineapple";
        // int numofFruits = fruits.length;
        // Arrays.sort(fruits);
        Arrays.fill(fruits, "kiwi");
        for (String fruit: fruits) {
            System.out.println(fruit);
        }
    }
}
