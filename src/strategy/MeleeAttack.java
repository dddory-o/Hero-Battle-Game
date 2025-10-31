package strategy;
import hero.Hero;

public class MeleeAttack implements AttackStrategy {
    private String name;
    private int damage;

    public MeleeAttack(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public void attack(Hero attacker, Hero target) {
        // Show the attack first
        attacker.notifyObservers(attacker.getName() + " used " + name + " for " + damage + " damage!");
        // Then apply the damage (this will trigger DefenseBuff logic)
        target.takeDamage(damage);
    }

    public String getName() { return name; }
    public int getDamage() { return damage; }
}
