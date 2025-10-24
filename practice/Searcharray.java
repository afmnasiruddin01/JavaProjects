public class Searcharray {
    public static void main(String[] args) {

        String[] fruits = { "apple", "banana", "cake" };
        String target = "cake1";

        boolean isfound = false;
        for (int i = 0; i < fruits.length; i++) {
            if (fruits[i].equals(target)) {
                System.out.println("this is the number index " + i);
                isfound = true;
                break;
            }
        }
        if (!isfound) {
            System.out.println("Element not found in the Array");
        }

    }

}
