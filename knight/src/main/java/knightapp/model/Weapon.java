package knightapp.model;

public abstract class Weapon extends Ammunition {
    private int attackDamage;

    public Weapon(String name, double weight, double cost, String material, int attackDamage) {
        super(name, weight, cost, material);
        this.attackDamage = attackDamage;
    }

    public int getAttackDamage() {
        return attackDamage;
    }
}
