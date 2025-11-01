package decorator;

import hero.Hero;


public class StrengthBuff extends HeroDecorator {
    private static final int ATTACK_BONUS = 15;
    
    public StrengthBuff(Hero hero) {
        super(hero);
        System.out.println("Strength Buff: +" + ATTACK_BONUS + " ATK to " + hero.getName());
    }
    
    @Override
    public int getAttackPower() {
        return decoratedHero.getAttackPower() + ATTACK_BONUS;
    }
}

