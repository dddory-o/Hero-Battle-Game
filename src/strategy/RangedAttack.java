package strategy;
import hero.Hero;

public class RangedAttack implements AttackStrategy {
    private String name;
    private int damage;

    public RangedAttack(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public void attack(Hero attacker, Hero target) {
        attacker.notifyObservers(attacker.getName() + " used " + name + " for " + damage + " damage!");
        target.takeDamage(damage);
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }
}
