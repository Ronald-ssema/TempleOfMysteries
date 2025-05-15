import java.util.Scanner;

public class GameManager {
    private static GameManager instance = null;

    private GameManager() {
        // Private constructor to prevent instantiation
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== WELCOME TO THE TEMPLE OF MYSTERIES ===");
        pause("You are a brave explorer on a quest to find the lost artifact of wisdom.");
        pause("You awaken in a damp, echoing chamber deep beneath the earth...");

        WorldFactory factory = new WorldFactory();
        Room entrance = factory.createWorld();

        Player player = new Player("Ronald", entrance);
        GameObserver observer = new GameObserver();
        observer.register(player);

        System.out.println(player.getCurrentRoomDescription());
        pause("A flickering torch reveals an ancient path leading north...");

        // Let the user control movement
        boolean gameRunning = true;
        while (gameRunning) {
            System.out.print("\nEnter a command (e.g., 'go north', 'take key', 'look', 'quit'): ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("quit")) {
                System.out.println("Exiting the game. Goodbye!");
                break;
            }

            if (command.startsWith("go")) {
                player.handleCommand(command);
            } else if (command.startsWith("take")) {
                String itemName = command.substring(5).trim();
                Item item = player.getCurrentRoom().takeItem(itemName);
                if (item != null) {
                    System.out.println("You picked up: " + item.getName() + " - " + item.getDescription());
                } else {
                    System.out.println("Item not found.");
                }
            } else if (command.equalsIgnoreCase("look")) {
                System.out.println(player.getCurrentRoomDescription());
            } else {
                System.out.println("Unknown command.");
            }

            // Sample trigger: if player enters Puzzle Chamber
            if (player.getCurrentRoom().getName().equals("Puzzle Chamber")) {
                observer.notifyAll("You hear a whisper: 'Prove your wisdom or perish.'");
                pause("A stone tablet lights up:");
                System.out.println("\"Solve this: What programming language powers billions of devices and runs on 3 billion phones?\"");
                System.out.print("Your answer: ");
                String answer = scanner.nextLine().trim();

                if (answer.equalsIgnoreCase("java")) {
                    pause("The walls slide open. You've passed the test of knowledge!");
                    Room finalChamber = new Room("Chamber of Wisdom", "A bright light shines on the legendary artifact!");
                    player.getCurrentRoom().setExit("north", finalChamber);
                } else {
                    pause("Wrong answer! The room begins to shake. You run back for safety.");
                    player.handleCommand("go west");
                }
            }

            // End game condition
            if (player.getCurrentRoom().getName().equals("Chamber of Wisdom")) {
                observer.notifyAll("Congratulations, Explorer! You’ve reached the heart of the temple.");
                pause("On a pedestal lies the Artifact of Knowledge — pulsing with power.");
                gameRunning = false;
            }
        }

        pause("As you exit the temple, sunlight breaks through a crack above...");
        System.out.println("=== Thank you for playing, Ronald. Your journey has just begun! ===");

        scanner.close();
    }

    private void pause(String message) {
        try {
            Thread.sleep(1800);
        } catch (InterruptedException e) {
            // Ignore
        }
        if (!message.isEmpty()) {
            System.out.println(message);
        }
    }
}