package ArrayList;

import java.util.ArrayList;

import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<String>();
        list.add("Apple");
        list.add("watermelon");
        list.add("Cherry");
        list.add("Banana");
        list.add("Strawberry");

        // list.remove(2); // Remove "Cherry" by index
        // list.remove("Banana"); // Remove "Banana" by value
        // list.set(1, "Blueberry"); // Change "Banana" to "Blueberry"

        System.out.println(list);
        System.out.println("Size of the list: " + list.size());
        System.out.println("Element at index 2: " + list.get(2));

        Collections.sort(list);
        System.out.println("Sorted list: " + list);
    }
}
