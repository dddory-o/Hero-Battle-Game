package hero;

import observer.Observer;
import strategy.AttackStrategy;
import java.util.*;

public abstract class Hero {
    protected String name;
    protected int health = 100;
    public AttackStrategy meleeAttack;
    public AttackStrategy rangedAttack;
    protected List<Observer> observers = new ArrayList<>();

    public Hero(String name) { this.name = name; }

    public String getName() { return name; }
    public int getHealth() { return health; }

    public void setMeleeAttack(AttackStrategy attack) { this.meleeAttack = attack; }
    public void setRangedAttack(AttackStrategy attack) { this.rangedAttack = attack; }

    public void registerObserver(Observer o) { observers.add(o); }
    public void notifyObservers(String msg) { for (Observer o : observers) o.update(msg); }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
        notifyObservers(name + " now has " + health + " XP left.");
    }

    public void attack(Hero target, AttackStrategy attack) {
        attack.attack(this, target);
    }

    public boolean isAlive() { return health > 0; }
}
