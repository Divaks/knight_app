package knightapp.model;

import java.util.Objects;

public abstract class Ammunition {
    private String name;
    private double weight;
    private double cost;
    private String material;

    public Ammunition(String name, double weight, double cost, String material) {
        this.name = name;
        this.weight = weight;
        this.cost = cost;
        this.material = material;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public double getCost() {
        return cost;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ammunition that = (Ammunition) o;
        return Double.compare(that.weight, weight) == 0 &&
                Double.compare(that.cost, cost) == 0 &&
                Objects.equals(name, that.name) &&
                Objects.equals(material, that.material);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weight, cost, material);
    }
}
