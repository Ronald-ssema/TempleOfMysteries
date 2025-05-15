public class Player {
    private String name;
    private Room currentRoom;

    public Player(String name, Room start) {
        this.name = name;
        this.currentRoom = start;
    }

    public void handleCommand(String cmd) {
        if (cmd.startsWith("go ")) {
            String direction = cmd.substring(3);
            Room nextRoom = currentRoom.getExit(direction);
            if (nextRoom != null) {
                currentRoom = nextRoom;
                System.out.println("You go " + direction + ".");
            } else {
                System.out.println("Can't go that way.");
            }
        }
    }

    public String getCurrentRoomDescription() {
        return currentRoom.getDescription();
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    // Additional update method for Observer Pattern
    public void update(String message) {
        System.out.println("[NOTIFY] " + message);
    }
}