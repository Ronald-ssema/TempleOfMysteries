//package game;
import java.util.ArrayList;
import java.util.List;

public class GameObserver {
    private List<Player> players = new ArrayList<>();

    public void register(Player player) {
        players.add(player);
    }

    public void notifyAll(String message) {
        for (Player p : players) {
            p.update(message);
        }
    }
}

