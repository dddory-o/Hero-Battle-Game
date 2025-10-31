package decorator;
import hero.Hero;
import strategy.AttackStrategy;

public class AttackBoostBuff extends HeroBuff {
    public AttackBoostBuff(Hero hero) {
        super(hero);
    }

    @Override
    public void notifyObservers(String msg) {
        hero.notifyObservers(msg);
    }

    @Override
    public void attack(Hero target, AttackStrategy attack) {
        int boosted = (int)(attack.getDamage() * 1.3);

        // Show buff activation message first
        notifyObservers(hero.getName() + " unleashes a power-up attack! Damage boosted by 30%!");

        // Then deal damage and show the attack details
        target.takeDamage(boosted);
        notifyObservers(hero.getName() + " used " + attack.getName() + " for " + boosted + " damage!");
    }
}
