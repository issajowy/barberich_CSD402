import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Rock_Paper_Scissors {
    private static final Map<Integer, String> CHOICES = Map.of( //creating the assignments of the variables Rock, Paper, and Scissors as 1, 2, and 3 respectively
            1, "Rock",
            2, "Paper",
            3, "Scissors"
    );

    private static final Set<String> WINNERS = Set.of( //determining the winning possibilities of this game
            "1-3", // Rock beats Scissors
            "2-1", // Paper covers Rock
            "3-2"  // Scissors cuts Paper
    );

    private static final Map<String, String> WIN_ACTIONS = Map.of( //giving the winning verb for pizzazz
            "1-3", "beats",
            "2-1", "covers",
            "3-2", "cuts"
    );

    private static String determineWinner(int userChoice, int computerChoice) { //the output for each winning scenario
        if (userChoice == computerChoice) {
            return "It's a tie!";
        }
        if (WINNERS.contains(userChoice + "-" + computerChoice)) {
            return "You win!";
        }
        return "Computer wins!";
    }

    private static String formatMatchup(int userChoice, int computerChoice) { //formatting the match ups
        //assigning each choice for the verb match up.
        String userName = CHOICES.get(userChoice);
        String computerName = CHOICES.get(computerChoice);

        if (userChoice == computerChoice) {
            return userName + " matches " + computerName;
        }

        // if user wins it matches the winning verb
        String userWinsKey = userChoice + "-" + computerChoice;
        if (WIN_ACTIONS.containsKey(userWinsKey)) {
            return userName + " " + WIN_ACTIONS.get(userWinsKey) + " " + computerName;
        }

        // if computer wins
        String computerWinsKey = computerChoice + "-" + userChoice;
        return computerName + " " + WIN_ACTIONS.get(computerWinsKey) + " " + userName;
    }

    public static void main(String[] args) {//main program
        //assigning the random choice from the computer
        Random random = new Random();


        //welcome message for the game
        System.out.println("-- Welcome to Rock-Paper-Scissors! --");
        System.out.println("Beat the computer by picking Rock, Paper, or Scissors.\n");

        //added for looping the game to keep playing
        try (Scanner scanner = new Scanner(System.in)) {
            boolean keepPlaying = true;

            while (keepPlaying) {
                int computerChoice = random.nextInt(3) + 1;
                int userChoice = 0;

                //Telling the user to input their choice in the form of a number 1-3
                while (true) {
                    System.out.print("Enter 1 for Rock, 2 for Paper, or 3 for Scissors: ");
                    if (scanner.hasNextInt()) {
                        userChoice = scanner.nextInt();
                        if (CHOICES.containsKey(userChoice)) {
                            break;
                        }
                    } else {
                        scanner.next();
                    }
                    System.out.println("Invalid Input: Enter 1, 2, or 3.");
                }

                //determining the winner through the code above
                String result = determineWinner(userChoice, computerChoice);
                //match up verb
                String matchup = formatMatchup(userChoice, computerChoice);


                //winner display
                System.out.println("\n--- Rock-Paper-Scissors Results ---");
                System.out.println("Your selection:     " + CHOICES.get(userChoice));
                System.out.println("Computer selection: " + CHOICES.get(computerChoice));
                System.out.println("Matchup:            " + matchup);
                System.out.println("Outcome:            " + result);

                //the play again loop using the while string, I did use reddit for this looping method https://www.reddit.com/r/learnjava/comments/nk51z3/help_with_while_loops/
                System.out.print("\nWould you like to play again? (y/n): ");
                String playAgain = scanner.next().trim();
                keepPlaying = playAgain.equalsIgnoreCase("y") || playAgain.equalsIgnoreCase("yes");
                System.out.println();
            }
        }

        System.out.println("Thanks for playing!");
    }
}