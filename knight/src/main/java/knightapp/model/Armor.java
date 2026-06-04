package knightapp.model;

public abstract class Armor extends Ammunition {
    private int defenseLevel;

    public Armor(String name, double weight, double cost, String material, int defenseLevel) {
        super(name, weight, cost, material);
        this.defenseLevel = defenseLevel;
    }

    public int getDefenseLevel() {
        return defenseLevel;
    }
}
