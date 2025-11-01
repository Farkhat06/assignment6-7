package hero;

import observer.BattleEvent;
import strategy.RangedAttackStrategy;

public class Archer extends Hero {
    private static final int ARCHER_HEALTH = 120;
    private static final int ARCHER_ATTACK = 28;
    private static final int ARCHER_DEFENSE = 7;
    private static final int MULTI_SHOT_COUNT = 3;
    private static final int MULTI_SHOT_DAMAGE_DIVISOR = 2;
    
    public Archer(String name) {
        super(name, ARCHER_HEALTH, ARCHER_ATTACK, ARCHER_DEFENSE);
        this.attackStrategy = new RangedAttackStrategy();
    }
    
    @Override
    public void useSpecialAbility(Hero target) {
        if (!isAlive) {
            System.out.println(name + " cannot use ability (defeated)");
            return;
        }
        
        System.out.println(name + " uses MULTI-SHOT!");
        
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.ATTACK,
            name,
            "Uses Multi-Shot on " + target.getName(),
            0
        ));
        
        int damagePerArrow = attackPower / MULTI_SHOT_DAMAGE_DIVISOR;
        
        for (int i = 1; i <= MULTI_SHOT_COUNT; i++) {
            if (!target.isAlive()) {
                break;
            }
            
            System.out.println("Arrow " + i);
            target.takeDamage(damagePerArrow);
        }
    }
    
    @Override
    public String getHeroType() {
        return "Archer";
    }
}


