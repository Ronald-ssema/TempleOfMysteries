import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    void testAddItem() {
        Room room = new Room("Test Room", "A test room");
        Player player = new Player("Tester", room);
        Item item = new Item("key", "A test key", "unlock", 1);
        player.addItem(item);
        assertEquals(item, player.getItem("key"));
    }

    @Test
    void testRemoveItem() {
        Room room = new Room("Test Room", "A test room");
        Player player = new Player("Tester", room);
        Item item = new Item("key", "A test key", "unlock", 1);
        player.addItem(item);
        player.removeItem("key");
        assertNull(player.getItem("key"));
    }

    @Test
    void testGetItemNotFound() {
        Room room = new Room("Test Room", "A test room");
        Player player = new Player("Tester", room);
        assertNull(player.getItem("nonexistent"));
    }
