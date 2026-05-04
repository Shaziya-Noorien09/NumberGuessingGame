import java.util.*;

public class NumberGuessing {

    public static void main(String[] args) {
        numGuess();
    }

    public static void numGuess() {
        int number = 1 + (int)(100 * Math.random());
        int k = 6;
        boolean guessed = false;

        Scanner sc = new Scanner(System.in);

        System.out.println("You have " + k + " chances to guess the number.");

        for (int i = 0; i < k; i++) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();

            if (guess == number) {
                System.out.println("Congrats! You are correct!!");
                guessed = true;
                break;
            } else if (guess < number) {
                System.out.println("The number is greater than " + guess);
            } else {
                System.out.println("The number is less than " + guess);
            }
        }

        if (!guessed) {
            System.out.println("You have exhausted the chances!!");
            System.out.println("The number was: " + number);
        }

        sc.close();
    }
}