import java.util.ArrayList;
import java.util.HashMap;

public class Room {
    private String name;
    private String description;
    private ArrayList<Item> items = new ArrayList<>();
    private HashMap<String, Room> exits = new HashMap<>();

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void setExit(String dir, Room room) {
        exits.put(dir, room);
    }

    public Room getExit(String dir) {
        return exits.get(dir);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public Item takeItem(String name) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                items.remove(item);
                return item;
            }
        }
        return null;
    }

    public String getDescription() {
        return name + ": " + description;
    }

    public String getName() {
        return name;
    }
}