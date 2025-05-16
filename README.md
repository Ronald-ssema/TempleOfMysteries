# CS1OP-CW1

Module Code: CS1OP

Assignment Title: Multiplayer Text Adventure Game – Temple of Mysteries

Student Number: 33026296

Actual hrs spent for the assignment: 35 hours 

Which Artificial Intelligence tools used (if applicable): ChatGPT

## Implementation Highlights

The Temple of Mysteries is a terminal-based, multiplayer text adventure game developed in Java. The game offers players an immersive exploration of a mysterious temple in search of the legendary Artifact of Wisdom. It incorporates robust gameplay mechanics, including turn-based multiplayer, interactive item usage, puzzle solving, and a flexible command-processing system.

The implementation showcases a thoughtful application of Object-Oriented Programming and key software design patterns. The Singleton pattern is applied in the GameManager class to ensure a single, centralized instance is responsible for game setup and state management. The Factory pattern is realized in the WorldFactory class, which modularly constructs the game world, allowing for scalable room generation and easy future expansion. The Observer pattern is used through a GameObserver class, which tracks and logs important player events like reaching the final room or quitting.

Players begin in a shared starting chamber and take turns exploring the temple by issuing commands such as go, look, take, use, inspect, inventory, help, or quit. Each command is interpreted and executed based on the player’s current room context, available items, and puzzle state. For instance, players can pick up items like keys or scrolls and use them to unlock doors or solve contextual puzzles. This system is designed to promote critical thinking and player interaction.

A key highlight is the turn-based multiplayer logic. The game dynamically manages active players, and when one player quits or wins, the game notifies others and updates accordingly. Inventory systems for each player include weight-based limitations, which encourages strategic choices regarding what to carry or leave behind. Puzzles are implemented to be interactive and player-specific, adding challenge and replayability.

AI tools such as ChatGPT were used ethically and effectively to support the development process. They assisted with generating method structures, resolving compile-time issues, and refactoring redundant code. However, all code suggestions were manually reviewed, tested, and adapted to fit the project’s goals, ensuring full understanding and originality.

The game was designed with clean, maintainable, and extensible code in mind. Each class has a single responsibility, and all major components are decoupled to allow future enhancements, such as saving game state, integrating a GUI, or extending the storylines.

Overall, this project reflects a deep understanding of software architecture and design principles, coupled with an engaging game narrative. It demonstrates the ability to design scalable systems, implement core gameplay mechanics, and integrate AI support tools responsibly — a strong foundation for future software development work.


## Introduction

The project involved designing and developing a multiplayer, terminal-based text adventure game titled Temple of Mysteries using Java. The game places players in an ancient, puzzle-filled 

temple where they take turns exploring interconnected rooms, collecting items, solving challenges, and ultimately attempting to reach the Chamber of Wisdom to win.

Key aspects of the project included:

Multiplayer Support: Players take turns navigating the temple in a shared game world.

Command-Based Interaction: A custom input system allows players to perform actions such as go, look, take, use, inventory, inspect, and quit.

Item and Puzzle Mechanics: Players can collect and use items to interact with puzzles or unlock new paths.

Design Pattern Integration: The game applies Singleton, Observer, and Factory patterns to structure code and manage game state.

AI Tool Support: ChatGPT was used to support debugging, code structure planning, and refactoring, contributing to both development efficiency and learning.

The project aimed to demonstrate practical understanding of object-oriented programming, clean software design, and responsible AI tool usage within a collaborative, interactive game experience.

## Requirements

The following are the requirements for the extended implementation of the Temple of Mysteries multiplayer text adventure game. They are prioritized from foundational functionality to advanced features and enhancements.

1. Core Game Framework

Implement a Singleton GameManager to control game flow.

 Allow player input via the terminal with command parsing (go, look, take, use, inventory, inspect, quit).

 Create a basic turn-based system to support multiple players in sequence.

 Add a WorldFactory to generate rooms, items, and puzzles dynamically.

2. Player and Room Interaction

 Develop the Player class to store player-specific data (inventory, current room).

 Design interconnected Room objects, each with descriptions and directions.

 Allow item collection and usage via the command system.

 Integrate an inventory system for players to carry and use items.

3. Puzzle System

 Add puzzles that require player actions or item usage to solve.

 Ensure puzzles can affect room states (e.g., unlocking a path).

 Allow puzzles to be specific to individual players for complexity.

4. Observer Pattern

 Implement an Observer system to broadcast game events (e.g., winning announcements).

 Allow registration/unregistration of players from the observer system.

5. Factory Pattern

 Use the Factory pattern (WorldFactory) to build and manage room and item creation for scalability and clarity.

6. Multiplayer Support

 Support for 2 or more players playing in turns within the same game session.

 Each player should have an independent inventory and progress.

7. Game Completion Logic

 Trigger end-game events (e.g., reaching the "Chamber of Wisdom").

 Declare the winning player and gracefully end the game.

8. User Experience Enhancements (Optional)

 Add help text for player guidance.

 Improve feedback messages (e.g., when trying to use an item incorrectly).

 Add more item effects (e.g., healing, reveal secret paths).

 Add a basic scoring or timing mechanism.




## Diagram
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

## Class Diagram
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

  ## Assumptions

Single Device, Local Multiplayer

The game is designed for local multiplayer gameplay via the terminal. It is assumed that all players are sharing one terminal input/output and take turns manually.

Turn-Based System

The implementation assumes a strict turn-based system, where only one player can act at a time, and the game waits for their command before moving on to the next player.

No Real-Time Networked Multiplayer

The project does not implement networked multiplayer or concurrent play. Multiplayer refers only to multiple players taking turns locally.

Player Input is Well-Formed

It is assumed that players will enter valid input formats. Basic command validation is included, but the system may not handle highly unexpected input (e.g., SQL injection or random symbols).

Players Act Independently

Each player is treated as an independent entity. They cannot trade items or directly interact with each other's inventory or stats.

Static World Layout

The room layout and puzzle structure are assumed to be static once the world is generated. Rooms and connections do not change dynamically unless affected by solving puzzles.

Puzzles Are Optional but Encouraged

It is assumed that not all players must solve every puzzle, but puzzle-solving provides significant progress or access to key game areas (e.g., "Chamber of Wisdom").

No Save/Load Functionality

The game is designed to run in a single session. It assumes players will complete the game in one sitting without the need to save or reload progress.

Terminal Output is Sufficient for UI

The game assumes a basic terminal environment with no need for graphical UI, sound, or advanced animations. Game feedback and interaction are entirely text-based.

AI Tools Assisted Code Writing, Not Full Generation

It is assumed that while tools like ChatGPT were used for guidance and code generation, the final implementation was reviewed, customized, and understood by the student to maintain academic integrity.

## Features

Multiplayer support (2+ players)

Dynamic room navigation and interaction

Puzzle solving

Item collection and inventory system

Observer pattern to broadcast important game events

Factory pattern for creating the game world

Singleton pattern to manage game state through GameManager

Command-line interface for player interaction

## Requirements:

Java 17 or higher

Terminal or command-line access

## How to Run:

Clone the Repository:

git clone https://github.com/your-username/temple-of-mysteries.git

cd temple-of-mysteries

## How to compile

javac *.java

# Run the Game:

java Main

## Play the Game:

Follow on-screen prompts to enter number of players and names.

Use commands like go, look, take, use, inventory, inspect, help, or quit


# Running Tests:

Unit tests are included in the tests/ directory. Use a Java testing framework like JUnit:

javac -cp .:junit-platform-console-standalone-1.8.1.jar tests/*.java

java -jar junit-platform-console-standalone-1.8.1.jar --class-path . --scan-class-path












## Getting started

To make it easy for you to get started with GitLab, here's a list of recommended next steps.

Already a pro? Just edit this README.md and make it your own. Want to make it easy? [Use the template at the bottom](#editing-this-readme)!

## Add your files

- [ ] [Create](https://docs.gitlab.com/ee/user/project/repository/web_editor.html#create-a-file) or [upload](https://docs.gitlab.com/ee/user/project/repository/web_editor.html#upload-a-file) files
- [ ] [Add files using the command line](https://docs.gitlab.com/topics/git/add_files/#add-files-to-a-git-repository) or push an existing Git repository with the following command:

```
cd existing_repo
git remote add origin https://csgitlab.reading.ac.uk/el026296/cs1op-cw1.git
git branch -M main
git push -uf origin main
```

## Integrate with your tools

- [ ] [Set up project integrations](https://csgitlab.reading.ac.uk/el026296/cs1op-cw1/-/settings/integrations)

## Collaborate with your team

- [ ] [Invite team members and collaborators](https://docs.gitlab.com/ee/user/project/members/)
- [ ] [Create a new merge request](https://docs.gitlab.com/ee/user/project/merge_requests/creating_merge_requests.html)
- [ ] [Automatically close issues from merge requests](https://docs.gitlab.com/ee/user/project/issues/managing_issues.html#closing-issues-automatically)
- [ ] [Enable merge request approvals](https://docs.gitlab.com/ee/user/project/merge_requests/approvals/)
- [ ] [Set auto-merge](https://docs.gitlab.com/user/project/merge_requests/auto_merge/)

## Test and Deploy

Use the built-in continuous integration in GitLab.

- [ ] [Get started with GitLab CI/CD](https://docs.gitlab.com/ee/ci/quick_start/)
- [ ] [Analyze your code for known vulnerabilities with Static Application Security Testing (SAST)](https://docs.gitlab.com/ee/user/application_security/sast/)
- [ ] [Deploy to Kubernetes, Amazon EC2, or Amazon ECS using Auto Deploy](https://docs.gitlab.com/ee/topics/autodevops/requirements.html)
- [ ] [Use pull-based deployments for improved Kubernetes management](https://docs.gitlab.com/ee/user/clusters/agent/)
- [ ] [Set up protected environments](https://docs.gitlab.com/ee/ci/environments/protected_environments.html)

***

# Editing this README

When you're ready to make this README your own, just edit this file and use the handy template below (or feel free to structure it however you want - this is just a starting point!). Thanks to [makeareadme.com](https://www.makeareadme.com/) for this template.

## Suggestions for a good README

Every project is different, so consider which of these sections apply to yours. The sections used in the template are suggestions for most open source projects. Also keep in mind that while a README can be too long and detailed, too long is better than too short. If you think your README is too long, consider utilizing another form of documentation rather than cutting out information.

## Name
Choose a self-explaining name for your project.

## Description
Let people know what your project can do specifically. Provide context and add a link to any reference visitors might be unfamiliar with. A list of Features or a Background subsection can also be added here. If there are alternatives to your project, this is a good place to list differentiating factors.

## Badges
On some READMEs, you may see small images that convey metadata, such as whether or not all the tests are passing for the project. You can use Shields to add some to your README. Many services also have instructions for adding a badge.

## Visuals
Depending on what you are making, it can be a good idea to include screenshots or even a video (you'll frequently see GIFs rather than actual videos). Tools like ttygif can help, but check out Asciinema for a more sophisticated method.

## Installation
Within a particular ecosystem, there may be a common way of installing things, such as using Yarn, NuGet, or Homebrew. However, consider the possibility that whoever is reading your README is a novice and would like more guidance. Listing specific steps helps remove ambiguity and gets people to using your project as quickly as possible. If it only runs in a specific context like a particular programming language version or operating system or has dependencies that have to be installed manually, also add a Requirements subsection.

## Usage
Use examples liberally, and show the expected output if you can. It's helpful to have inline the smallest example of usage that you can demonstrate, while providing links to more sophisticated examples if they are too long to reasonably include in the README.

## Support
Tell people where they can go to for help. It can be any combination of an issue tracker, a chat room, an email address, etc.

## Roadmap
If you have ideas for releases in the future, it is a good idea to list them in the README.

## Contributing
State if you are open to contributions and what your requirements are for accepting them.

For people who want to make changes to your project, it's helpful to have some documentation on how to get started. Perhaps there is a script that they should run or some environment variables that they need to set. Make these steps explicit. These instructions could also be useful to your future self.

You can also document commands to lint the code or run tests. These steps help to ensure high code quality and reduce the likelihood that the changes inadvertently break something. Having instructions for running tests is especially helpful if it requires external setup, such as starting a Selenium server for testing in a browser.

## Authors and acknowledgment
Show your appreciation to those who have contributed to the project.

## License
For open source projects, say how it is licensed.

## Project status
If you have run out of energy or time for your project, put a note at the top of the README saying that development has slowed down or stopped completely. Someone may choose to fork your project or volunteer to step in as a maintainer or owner, allowing your project to keep going. You can also make an explicit request for maintainers.
