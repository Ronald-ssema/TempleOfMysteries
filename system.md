---
config:
  theme: redux
---
graph TD
    A[Main.java or GameManager] -->|Creates| B[WorldFactory]
    B -->|Builds| C[Room]
    A -->|Instantiates| D[Player]
    D -->|Interacts with| C
    A -->|Registers| E[GameObserver]
    E -->|Notifies| D
    C -->|Contains| F[Item]

