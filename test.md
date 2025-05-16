```mermaid
graph TD;
A-->B;
A-->C;
B-->D;
C-->D;
```


```mermaid
graph TD;
Main(Main.java) --> GM[GameManager];
GM --> WF[WorldFactory];
GM -->|Registers| Obs[GameObserver];
GM -->|Controls| Player;
Player --> Room;
Room --> Puzzle;
Room --> Item;
```

