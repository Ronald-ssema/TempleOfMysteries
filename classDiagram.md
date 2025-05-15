---
config:
  theme: redux
---
classDiagram
    class GameManager {
        - instance: GameManager
        + getInstance(): GameManager
        + run(): void
    }

    class WorldFactory {
        + createWorld(): Room
    }

    class Room {
        - name: String
        - description: String
        - items: ArrayList<Item>
        - exits: HashMap<String, Room>
        + setExit(dir: String, room: Room): void
        + getExit(dir: String): Room
        + addItem(item: Item): void
        + takeItem(name: String): Item
        + getName(): String
        + getDescription(): String
    }

    class Player {
        - name: String
        - currentRoom: Room
        + handleCommand(cmd: String): void
        + getCurrentRoomDescription(): String
        + getCurrentRoom(): Room
        + update(message: String): void
    }

    class GameObserver {
        - players: List<Player>
        + register(player: Player): void
        + notifyAll(message: String): void
    }
