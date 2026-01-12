import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Random;

public class GuessTheNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int num = random.nextInt(10) + 1;
        int guess = 0;
        System.out.println("Welcome to 'Guess the Number'!");
        System.out.println("I'm thinking of a number between 1 and 10.");

        while(true){
            System.out.print("Enter your guess: ");
            try {
                guess = input.nextInt();
                if(guess > 10 || guess < 1){
                    try {
                        throw new IllegalArgumentException("Error: Please guess a number between 1 and 10.");
                    } catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                        System.out.println();
                        continue;
                    }
                }
            } catch(InputMismatchException e){
                System.out.println("Error: That's not a valid number. Please enter an integer.");
                input.next();
                System.out.println();
                continue;
            } 
            if(guess == num){
                break;
            }
            else{
                System.out.println("Try again!");
                System.out.println();
            }
        }
        System.out.println("Congratulations! You guessed the right number!");
        input.close();
    }

}
