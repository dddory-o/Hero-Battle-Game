package decorator;
import hero.Hero;

public abstract class HeroBuff extends Hero {
    protected Hero hero;

    public HeroBuff(Hero hero) {
        super(hero.getName());
        this.hero = hero;
    }
}
