package knightapp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AmmunitionTest {

    @Test
    void testGetters() {
        Helmet helmet = new Helmet("Steel Helm", 2.5, 100.0, "Steel", 15);
        assertEquals("Steel Helm", helmet.getName());
        assertEquals(2.5, helmet.getWeight());
        assertEquals(100.0, helmet.getCost());
        assertEquals("Steel", helmet.getMaterial());
        assertEquals(15, helmet.getDefenseLevel());
    }

    @Test
    void testEqualsAndHashCode() {
        Sword sword1 = new Sword("Excalibur", 3.0, 500.0, "Magic", 50);
        Sword sword2 = new Sword("Excalibur", 3.0, 500.0, "Magic", 50);
        Sword sword3 = new Sword("Common Sword", 2.0, 50.0, "Iron", 10);

        assertEquals(sword1, sword2);
        assertEquals(sword1.hashCode(), sword2.hashCode());
        assertNotEquals(sword1, sword3);
        assertNotEquals(sword1, null);
        assertNotEquals(sword1, new Object());
    }
}