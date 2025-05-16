import java.util.*;

public class GameObserver {
    private List<Player> players = new ArrayList<>();

    public void register(Player p) {
        players.add(p);
    }

    public void unregister(Player p) {
        players.remove(p);
    }

    public void notifyAll(String msg) {
        for (Player p : players) {
            p.update(msg);
        }
    }
}


