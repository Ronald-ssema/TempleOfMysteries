flowchart TD
    Main(Main.java) --> GM[GameManager]
    GM --> WF[WorldFactory]
    GM -->|Registers| Obs[GameObserver]
    GM -->|Controls| Player
    Player --> Room
    Room --> Puzzle
    Room --> Item

