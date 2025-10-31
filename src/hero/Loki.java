package hero;
import strategy.MeleeAttack;
import strategy.RangedAttack;

public class Loki extends Hero {
    public Loki() {
        super("Loki");
        this.meleeAttack = new MeleeAttack("Dark Slash", 20);
        this.rangedAttack = new RangedAttack("Shadow Spear", 25);
    }

    public void randomAttack(Hero target) {
        if (Math.random() > 0.5)
            meleeAttack.attack(this, target);
        else
            rangedAttack.attack(this, target);
    }
}
