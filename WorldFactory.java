//package game;
public class WorldFactory {
    public Room createWorld() {
        Room start = new Room("Start Room", "You are in a small room.");
        Room treasure = new Room("Treasure Room", "This room sparkles with treasure.");

        Item key = new Item("key", "A rusty key.");
        start.addItem(key);
        start.setExit("north", treasure);

        return start;
    }
}