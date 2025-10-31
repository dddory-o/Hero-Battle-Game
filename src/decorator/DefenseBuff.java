package decorator;
import hero.Hero;

public class DefenseBuff extends HeroBuff {
    public DefenseBuff(Hero hero) {
        super(hero);
    }

    @Override
    public void notifyObservers(String msg) {
        hero.notifyObservers(msg);
    }

    @Override
    public void takeDamage(int dmg) {
        int reduced = (int)(dmg * 0.5);
        hero.takeDamage(reduced);
        // Moved after Loki’s message, but before HP update message
        notifyObservers(hero.getName() + " activates defense buff! Damage reduced to " + reduced);
    }
}
