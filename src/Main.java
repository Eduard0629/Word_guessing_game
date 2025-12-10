import java.util.Scanner;
public class Main{
    static char askReplay(Scanner input) {
        String userInput;
        do {
            System.out.println("Press [p] to play again or [q] to quit!");
            userInput = input.nextLine().trim();
            if (userInput.isEmpty() || !(userInput.equals("p") || userInput.equals("q"))) {
                System.out.println("Invalid input. Please type only [p] or [q].");
            }
        } while (userInput.isEmpty() || !(userInput.equals("p") || userInput.equals("q")));
        return userInput.charAt(0);
    }
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Word Guesser Game!");
        String theWordToGuess = "computer";
        char[] display = new char[theWordToGuess.length()];
        for (int i = 0; i < theWordToGuess.length(); i++) {
            display[i] = '_';
        }
        int attempts;
        int length;
        char continueGame = 'p';
        while (continueGame == 'p') {
            attempts = 5;
            for (int i = 0; i < theWordToGuess.length(); i++) {
                display[i] = '_';
            }
            while (attempts > 0) {
                System.out.print("You have " + attempts + " attempts remaining to guess the secret word: ");
                for (char c : display)
                    System.out.print(c + " ");
                System.out.println();
                System.out.print("> ");
                String guess = input.nextLine();
                guess = guess.toLowerCase();
                length = Math.min(guess.length(), theWordToGuess.length());
                for (int i = 0; i < length; i++) {
                    if (guess.charAt(i) == theWordToGuess.charAt(i))
                        display[i] = guess.charAt(i);
                }

                String displayString = new String(display);
                if (displayString.equals(theWordToGuess)) {
                    System.out.println("You guessed the secret word: " + theWordToGuess);
                    continueGame = askReplay(input);
                    break;
                } else {
                    attempts--;
                    System.out.println("Not quite! Try again. You have " + attempts + " attempts left.");
                }
            }
            if (attempts == 0) {
                System.out.println("You lost! The secret word was: " + theWordToGuess);
                continueGame = askReplay(input);
            }
        }
    }
}
