package knightapp.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KnightTest {

    private Knight knight;
    private Helmet helmet;
    private Sword sword;
    private Boots boots;
    private Bow bow;

    @BeforeEach
    void setUp() {
        knight = new Knight("Richard the Lionheart");
        helmet = new Helmet("Iron Helmet", 2.0, 100.0, "Iron", 15);
        sword = new Sword("Excalibur", 3.5, 500.0, "Magic Steel", 50);
        boots = new Boots("Leather Boots", 1.0, 50.0, "Leather", 5);
        bow = new Bow("Longbow", 1.5, 150.0, "Wood", 30);
    }

    @Test
    void testEquipAndGetEquipment() {
        knight.equip(helmet);

        List<Ammunition> equipment = knight.getEquipment();
        assertEquals(1, equipment.size(), "Equipment size should be 1");
        assertTrue(equipment.contains(helmet), "Equipment should contain the helmet");
    }

    @Test
    void testEquipNullValue() {
        knight.equip(null);
        assertEquals(0, knight.getEquipment().size(), "Equipping null should not add anything");
    }

    @Test
    void testUnequip() {
        knight.equip(sword);
        knight.equip(boots);

        knight.unequip(sword);

        assertEquals(1, knight.getEquipment().size(), "Size should decrease after unequipping");
        assertFalse(knight.getEquipment().contains(sword), "Sword should be removed");
        assertTrue(knight.getEquipment().contains(boots), "Boots should remain");
    }

    @Test
    void testCalculateTotalCost() {
        knight.equip(sword); // 500.0
        knight.equip(boots); // 50.0
        knight.equip(bow);   // 150.0

        double expectedCost = 500.0 + 50.0 + 150.0;
        assertEquals(expectedCost, knight.calculateTotalCost(), 0.001, "Total cost calculation is incorrect");
    }

    @Test
    void testCalculateTotalWeight() {
        knight.equip(helmet); // 2.0
        knight.equip(sword);  // 3.5

        double expectedWeight = 2.0 + 3.5;
        assertEquals(expectedWeight, knight.calculateTotalWeight(), 0.001, "Total weight calculation is incorrect");
    }

    @Test
    void testSortByWeight() {
        knight.equip(sword);  // 3.5
        knight.equip(boots);  // 1.0
        knight.equip(helmet); // 2.0

        knight.sortByWeight();
        List<Ammunition> sorted = knight.getEquipment();

        assertEquals(boots, sorted.get(0), "Boots should be first (lightest)");
        assertEquals(helmet, sorted.get(1), "Helmet should be second");
        assertEquals(sword, sorted.get(2), "Sword should be last (heaviest)");
    }

    @Test
    void testFindByPriceRange() {
        knight.equip(sword);  // 500.0
        knight.equip(helmet); // 100.0
        knight.equip(boots);  // 50.0
        knight.equip(bow);    // 150.0

        List<Ammunition> found = knight.findByPriceRange(80.0, 200.0);

        assertEquals(2, found.size(), "Should find exactly 2 items");
        assertTrue(found.contains(helmet), "Should contain Helmet (100.0)");
        assertTrue(found.contains(bow), "Should contain Bow (150.0)");

        assertFalse(found.contains(sword), "Should NOT contain Sword (500.0)");
        assertFalse(found.contains(boots), "Should NOT contain Boots (50.0)");
    }
}
