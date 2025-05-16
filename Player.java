import java.util.*;

public class Player {
    private String name;
    private Room currentRoom;
    private List<Item> inventory;
    private int health;
    private int weightLimit = 20;

    public Player(String name, Room startingRoom) {
        this.name = name;
        this.currentRoom = startingRoom;
        this.inventory = new ArrayList<>();
        this.health = 100;
    }

    public String getName() {
        return name;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public String getCurrentRoomDescription() {
        return currentRoom.getDescription();
    }

    public void update(String message) {
        System.out.println("[Notification to " + name + "]: " + message);
    }

    public void handleCommand(String command, Scanner scanner) {
        String[] parts = command.split(" ", 2);
        String cmd = parts[0].toLowerCase();
        String arg = parts.length > 1 ? parts[1] : "";

        switch (cmd) {
            case "go":
                if (arg.isEmpty()) {
                    System.out.println("Go where?");
                    break;
                }
                Room next = currentRoom.getExit(arg);
                if (next == null) {
                    System.out.println("You can't go that way.");
                } else {
                    currentRoom = next;
                    System.out.println("You moved " + arg + ".");
                }
                break;
            case "look":
                System.out.println(currentRoom.getDescription());
                break;
            case "take":
                if (arg.isEmpty()) {
                    System.out.println("Take what?");
                    break;
                }
                Item item = currentRoom.takeItem(arg);
                if (item == null) {
                    System.out.println("No such item here.");
                } else {
                    if (getInventoryWeight() + item.getWeight() > weightLimit) {
                        System.out.println("Too heavy to carry.");
                        currentRoom.addItem(item);
                    } else {
                        inventory.add(item);
                        System.out.println("Picked up: " + item.getName());
                    }
                }
                break;
            case "inventory":
                if (inventory.isEmpty()) {
                    System.out.println("Inventory is empty.");
                } else {
                    System.out.println("Inventory:");
                    for (Item i : inventory) {
                        System.out.println(" - " + i);
                    }
                    System.out.println("Total weight: " + getInventoryWeight() + "/" + weightLimit);
                }
                break;
            case "inspect":
                if (arg.isEmpty()) {
                    System.out.println("Inspect what?");
                    break;
                }
                Item found = findItem(arg);
                if (found == null) {
                    System.out.println("You don't have that item.");
                } else {
                    System.out.println(found);
                }
                break;
            case "use":
                if (arg.isEmpty()) {
                    System.out.println("Use what?");
                    break;
                }
                Item toUse = findItem(arg);
                if (toUse == null) {
                    System.out.println("You don't have that item.");
                } else {
                    toUse.applyEffect(this);
                }
                break;
            case "drop":
                if (arg.isEmpty()) {
                    System.out.println("Drop what?");
                    break;
                }
                Item toDrop = findItem(arg);
                if (toDrop == null) {
                    System.out.println("You don't have that item.");
                } else {
                    inventory.remove(toDrop);
                    currentRoom.addItem(toDrop);
                    System.out.println("Dropped: " + toDrop.getName());
                }
                break;
            case "help":
                System.out.println("Commands: go <dir>, look, take <item>, use <item>, drop <item>, inventory, inspect <item>, help, quit");
                break;
            case "stats":
                System.out.println("Health: " + health);
                System.out.println("Weight: " + getInventoryWeight() + "/" + weightLimit);
                break;
            case "players":
                System.out.println("Feature not implemented yet.");
                break;
            default:
                System.out.println("Unknown command. Type 'help' for commands.");
        }
    }

    public boolean hasItem(String itemName) {
        for (Item i : inventory) {
            if (i.getName().equalsIgnoreCase(itemName)) return true;
        }
        return false;
    }

    public void modifyHealth(int amount) {
        health = Math.min(100, health + amount);
    }

    private Item findItem(String name) {
        for (Item i : inventory) {
            if (i.getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return null;
    }

    private int getInventoryWeight() {
        int total = 0;
        for (Item i : inventory) total += i.getWeight();
        return total;
    }
}
