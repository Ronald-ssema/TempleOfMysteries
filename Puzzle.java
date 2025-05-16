import java.util.Scanner;

public class Puzzle {
    private String question;
    private String answer;
    private String requiredItem;
    private boolean solved = false;

    public Puzzle(String question, String answer, String requiredItem) {
        this.question = question;
        this.answer = answer;
        this.requiredItem = requiredItem;
    }

    public boolean isSolved() {
        return solved;
    }

    public boolean trySolve(Player player, Scanner scanner) {
        if (solved) return true;

        if (!player.hasItem(requiredItem)) {
            System.out.println("You need a " + requiredItem + " to attempt the puzzle.");
            return false;
        }

        System.out.println("Puzzle: " + question);
        System.out.print("Answer: ");
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase(answer)) {
            System.out.println("Correct!");
            solved = true;
            return true;
        } else {
            System.out.println("Incorrect. Try again later.");
            return false;
        }
    }
}
