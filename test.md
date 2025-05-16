---
config:
  theme: redux
---
```mermaid
  classDiagram
    class GameManager {
        -GameManager instance
        +getInstance()
        +run()
    }

    class Player {
        -String name
        -Room currentRoom
        -List~Item~ inventory
        +handleCommand(String, Scanner)
        +getCurrentRoomDescription()
    }

    class Room {
        -String name
        -Map~String, Room~ exits
        -List~Item~ items
        -Puzzle puzzle
        +getName()
        +getPuzzle()
        +addExit(String, Room)
    }

    class Item {
        -String name
        -String description
        -int weight
        -String effect
    }

    class Puzzle {
        -String question
        -String answer
        -boolean solved
        +trySolve(Player, Scanner)
    }

    class GameObserver {
        -List~Player~ players
        +notifyAll(String)
        +register(Player)
        +unregister(Player)
    }

    class WorldFactory {
        +createWorld(): Room
    }

    GameManager --> Player
    Player --> Room
    Room --> Puzzle
    Room --> Item
    GameManager --> GameObserver
    GameManager --> WorldFactory
  ```