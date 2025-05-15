---
config:
  theme: redux
---
flowchart TD
    A["Main"] --> B["GameManager Singleton"]
    B --> C["WorldFactory (Factory)"]
    B --> D["Player"]
    B --> E["Room"]
    D --> F["GameObserver (Observer)"]
    E --> G["Item"]

classDiagram
    class GameManager {
        + getInstance()
        + run()
    }

    class WorldFactory {
        + createWorld(): Room
    }

    class Room {
        - name
        - description
        - items
        - exits
        + setExit(exit: Room)
        + getExit(): Room
        + addItem(item: Item)
        + takeItem(item: Item)
    }

    class Item {
        - name
        - description
        + getName(): String
    }

    class Player {
        - name
        - currentRoom
        + handleCommand(command: String)
        + update()
    }

    class GameObserver {
        - players
        + register(player: Player)
        + notifyAll()
    }

    GameManager --> WorldFactory
    GameManager --> Player
    GameManager --> Room
    Player --> GameObserver
    Room --> Item
