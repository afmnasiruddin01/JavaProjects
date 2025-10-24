package wrapperClasses;

public class Main {
    public static void main(String[] args) {
        /*
         * // Autoboxing
         * Integer a = 123;
         * Double b = 3.14;
         * Character c = 'A';
         * Boolean d = true;
         * String str = "Hello";
         * System.out.println("Integer value: " + a);
         * System.out.println("Double value: " + b);
         * System.out.println("Character value: " + c);
         * System.out.println("Boolean value: " + d);
         * System.out.println("String value: " + str);
         * // Unboxing
         * int x = a;
         * double y = b;
         * char z = c;
         * boolean w = d;
         * System.out.println("Unboxed Integer: " + x);
         * System.out.println("Unboxed Double: " + y);
         * System.out.println("Unboxed Character: " + z);
         * System.out.println("Unboxed Boolean: " + w);
         * 
         */
        // Using Wrapper Class Methods
        /*
         * String a = Integer.toString(123);
         * String b = Double.toString(3.14);
         * String c = Character.toString('A');
         * String d = Boolean.toString(true);
         * String str = a + " " + b + " " + c + " " + d;
         * System.out.println("String value of Integer: " + a);
         * System.out.println("String value of Double: " + b);
         * System.out.println("String value of Character: " + c);
         * System.out.println("String value of Boolean: " + d);
         * 
         * System.out.println("Combined String: " + str);
         */
        /*
         * int a = Integer.parseInt("123");
         * double b = Double.parseDouble("3.14");
         * char c = "Pizza".charAt(0); // Character.parseChar does not exist
         * boolean d = Boolean.parseBoolean("true");
         * String str = a + " " + b + " " + c + " " + d;
         * 
         * System.out.println("Combined String: " + str);
         * 
         */

        char letter = 'A';

        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isDigit(letter));
        System.out.println(Character.isWhitespace(letter));
        System.out.println(Character.isUpperCase(letter));
        System.out.println(Character.isLowerCase(letter));
    }
}
