package knightapp.service;

import knightapp.db.AmmunitionDAO;
import knightapp.model.Ammunition;
import knightapp.model.Helmet;
import knightapp.model.Sword;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KnightServiceTest {
    private KnightService service;
    private Ammunition sword;
    private Ammunition helmet;

    private boolean isAscending = true;

    @BeforeEach
    void setUp() {
        // Обов'язкове очищення перед кожним тестом
        new AmmunitionDAO().clearAllForKnight(1);

        service = new KnightService("Test Knight");
        sword = new Sword("Test Sword", 3.0, 100.0, "Steel", 50);
        helmet = new Helmet("Test Helmet", 2.0, 50.0, "Iron", 20);
    }

    @Test
    void testEquipAndGetEquipment() {
        service.equipItem(sword);
        assertEquals(1, service.getEquipment().size());
        assertTrue(service.getEquipment().contains(sword));
    }

    @Test
    void testUnequipItem() {
        service.equipItem(sword);
        service.unequipItem(sword);
        assertEquals(0, service.getEquipment().size());
    }

    @Test
    void testCalculateTotals() {
        service.equipItem(sword);
        service.equipItem(helmet);
        assertEquals(150.0, service.getTotalCost());
        assertEquals(5.0, service.getTotalWeight());
    }

    @Test
    void testSortByWeight() {
        service.equipItem(sword);   // вага 3.0
        service.equipItem(helmet);  // вага 2.0

        List<Ammunition> sorted = service.sortByWeight(true);

        assertEquals(helmet, sorted.get(0));
    }

    @Test
    void testFindByPriceRange() {
        service.equipItem(sword);
        service.equipItem(helmet);
        var found = service.findByPriceRange(40, 60);
        assertEquals(1, found.size());
        assertEquals(helmet, found.get(0));
    }
}