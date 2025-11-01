package decorator;

import hero.Hero;


public class DefenseBuff extends HeroDecorator {
    private static final int DEFENSE_BONUS = 10;
    
    public DefenseBuff(Hero hero) {
        super(hero);
        System.out.println("Defense Buff: +" + DEFENSE_BONUS + " DEF to " + hero.getName());
    }
    
    @Override
    public int getDefense() {
        return decoratedHero.getDefense() + DEFENSE_BONUS;
    }
}

