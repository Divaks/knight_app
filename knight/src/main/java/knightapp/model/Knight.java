package knightapp.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Knight {
    private String name;
    private List<Ammunition> equipment;

    public Knight(String name) {
        this.name = name;
        this.equipment = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Ammunition> getEquipment() {
        return equipment;
    }

    public void equip(Ammunition item) {
        if (item != null) {
            equipment.add(item);
        }
    }

    public void unequip(Ammunition item) {
        equipment.remove(item);
    }

    public double calculateTotalCost() {
        return equipment.stream()
                .mapToDouble(Ammunition::getCost)
                .sum();
    }

    public double calculateTotalWeight() {
        return equipment.stream()
                .mapToDouble(Ammunition::getWeight)
                .sum();
    }

    public void sortByWeight() {
        equipment.sort(Comparator.comparingDouble(Ammunition::getWeight));
    }

    public List<Ammunition> findByPriceRange(double minPrice, double maxPrice) {
        return equipment.stream()
                .filter(item -> item.getCost() >= minPrice && item.getCost() <= maxPrice)
                .collect(Collectors.toList());
    }
}