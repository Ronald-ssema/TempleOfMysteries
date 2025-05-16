import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {

    @Test
    void testRoomLinking() {
        Room room1 = new Room("Room1", "The first room");
        Room room2 = new Room("Room2", "The second room");
        room1.setExit("north", room2);
        assertEquals(room2, room1.getExit("north"));
    }

    @Test
    void testGetExit() {
        Room room = new Room("Room", "Just a room");
        assertNull(room.getExit("south"));
    }
}
