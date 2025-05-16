import java.util.*;

public class GameManager {
    private static GameManager instance = null;

    private GameManager() {}

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== WELCOME TO THE TEMPLE OF MYSTERIES ===");
        pause("You are brave explorers seeking the Artifact of Wisdom.");

        WorldFactory factory = new WorldFactory();
        Room startRoom = factory.createWorld();

        System.out.print("Enter number of players: ");
        int numPlayers = Integer.parseInt(scanner.nextLine());
        List<Player> players = new ArrayList<>();
        GameObserver observer = new GameObserver();

        for (int i = 0; i < numPlayers; i++) {
            System.out.print("Enter name for player " + (i + 1) + ": ");
            String name = scanner.nextLine();
            Player p = new Player(name, startRoom);
            players.add(p);
            observer.register(p);
        }

        int currentPlayerIndex = 0;
        boolean gameRunning = true;

        while (gameRunning && !players.isEmpty()) {
            Player player = players.get(currentPlayerIndex);
            System.out.println("\n-- " + player.getName() + "'s turn --");
            System.out.println(player.getCurrentRoomDescription());
            System.out.print("Command (go/look/take/use/inventory/inspect/help/quit): ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("quit")) {
                System.out.println(player.getName() + " has quit the game.");
                observer.unregister(player);
                players.remove(player);
                if (players.isEmpty()) {
                    gameRunning = false;
                } else {
                    currentPlayerIndex %= players.size();
                }
                continue;
            }

            player.handleCommand(command, scanner);

            Room current = player.getCurrentRoom();
            Puzzle puzzle = current.getPuzzle();
            if (puzzle != null && !puzzle.isSolved()) {
                puzzle.trySolve(player, scanner);
            }

            if ("Chamber of Wisdom".equals(current.getName())) {
                observer.notifyAll(player.getName() + " has reached the artifact. You win!");
                gameRunning = false;
            }

            if (!players.isEmpty()) {
                currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            }
        }

        scanner.close();
    }

    private void pause(String message) {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            // ignore
        }
        System.out.println(message);
    }

    public static void main(String[] args) {
        GameManager.getInstance().run();
    }
}

