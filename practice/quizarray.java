import java.util.Scanner;

public class quizarray {

    public static void main(String[] args) {
        // Java quize game
        Scanner scanner = new Scanner(System.in);
        // Questions array[]
        String[] questions = { "1. What is your school name?",
                "2. what is favorite color?",
                "3. what is the name of national fruit?",
                "4. what is the name of your subject?",
                "5. what is the name national university?" };
        // Options array[][]
        String[][] options = { { "1. abc", "2. cbd", "3.bcpc" },
                { "1.red", "2. blue", "3. black" },
                { "1. jackfruit", "2. mango", "3. pinapple" },
                { "1. Bangla", "2. English", "3. Science" },
                { "1. gasi", "2. jest", "3 Buet" } };

        // Declare variables
        int[] answers = { 3, 2, 1, 3, 3 };
        int score = 0;
        int guess;
        // welcome message
        System.out.println("""
                *****************************
                ******Welcome to Quiz********
                *****************************
                """);
        // question (loop)
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }
            System.out.println("Guess the currect number (ans): ");
            guess = scanner.nextInt();
            if (guess == answers[i]) {
                System.out.println("Right Answer");
                score++;
            } else {
                System.out.println("Wrong answer");
            }
        }
        System.out.println("You have scored for Right answer: " + score + " nos");

        scanner.close();

    }
}
