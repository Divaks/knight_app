package knightapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import knightapp.db.AmmunitionDAO;
import knightapp.model.Ammunition;
import knightapp.model.Knight;

import java.util.List;
import java.util.stream.Collectors;

public class KnightService {
    private final Knight knight;
    private final AmmunitionDAO dao;
    private final int knightId = 1;
    private static final Logger logger = LoggerFactory.getLogger(KnightService.class);

    public KnightService(String knightName) {
        this.knight = new Knight(knightName);
        this.dao = new AmmunitionDAO();
        logger.info("KnightService initialized for knight: {}", knightName);

        List<Ammunition> savedItems = dao.loadAllForKnight(knightId);
        for (Ammunition item : savedItems) {
            this.knight.equip(item);
        }
    }

    public void equipItem(Ammunition item) {
        if (item != null) {
            knight.equip(item);
            dao.save(item, knightId);
            logger.info("Knight equiped new item: {} (Price: {})", item.getName(), item.getCost());
        }
        logger.warn("Trying to initialize empty item (null).");
    }

    public void unequipItem(Ammunition item) {
        if (item != null) {
            knight.unequip(item);
        }
    }

    public List<Ammunition> getEquipment() {
        return knight.getEquipment();
    }

    public List<Ammunition> sortByWeight(boolean ascending) {
        logger.info("Weight Sort is called. Ascending: {}", ascending);
        return knight.getEquipment().stream()
                .sorted((a1, a2) -> ascending ?
                        Double.compare(a1.getWeight(), a2.getWeight()) :
                        Double.compare(a2.getWeight(), a1.getWeight()))
                .collect(Collectors.toList());
    }

    public List<Ammunition> findByPriceRange(double min, double max) {
        logger.info("Price Sort is called: min {} max {}", min, max);
        return knight.findByPriceRange(min, max);
    }

    public double getTotalCost() {
        return knight.calculateTotalCost();
    }

    public double getTotalWeight() {
        return knight.calculateTotalWeight();
    }
}
