public class WorldFactory {
    public Room createWorld() {
        Room start = new Room("Start Room", "You are in a dusty starting chamber.");
        Room puzzleRoom = new Room("Puzzle Room", "Mysterious symbols cover the walls.");
        Room wisdom = new Room("Chamber of Wisdom", "The final chamber glowing with light.");

        Item key = new Item("key", "An ancient, rusty key.", "unlock", 1, 0);
        Item potion = new Item("potion", "A glowing healing potion.", "heal", 2, 5000);

        start.addItem(key);
        puzzleRoom.addItem(potion);

        Puzzle puzzle = new Puzzle("What is the capital of France?", "Paris", "key");
        puzzleRoom.setPuzzle(puzzle);

        start.setExit("north", puzzleRoom);
        puzzleRoom.setExit("east", wisdom);

        return start;
    }
}
