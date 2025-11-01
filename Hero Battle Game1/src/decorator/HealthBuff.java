package decorator;

import hero.Hero;


public class HealthBuff extends HeroDecorator {
    private static final int HEALTH_BONUS = 50;
    
    public HealthBuff(Hero hero) {
        super(hero);
        System.out.println("Health Buff: +" + HEALTH_BONUS + " HP to " + hero.getName());
    }
    
    @Override
    public int getMaxHealth() {
        return decoratedHero.getMaxHealth() + HEALTH_BONUS;
    }
}

