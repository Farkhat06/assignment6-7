package hero;

import observer.BattleEvent;
import strategy.MagicAttackStrategy;

public class Mage extends Hero {
    private static final int MAGE_HEALTH = 100;
    private static final int MAGE_ATTACK = 30;
    private static final int MAGE_DEFENSE = 5;
    private static final int ARCANE_BLAST_MULTIPLIER = 2;
    
    public Mage(String name) {
        super(name, MAGE_HEALTH, MAGE_ATTACK, MAGE_DEFENSE);
        this.attackStrategy = new MagicAttackStrategy();
    }
    
    @Override
    public void useSpecialAbility(Hero target) {
        if (!isAlive) {
            System.out.println(name + " cannot use ability (defeated)");
            return;
        }
        
        System.out.println(name + " casts ARCANE BLAST!");
        
        int magicDamage = attackPower * ARCANE_BLAST_MULTIPLIER;
        
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.ATTACK,
            name,
            "Casts Arcane Blast on " + target.getName(),
            magicDamage
        ));
        
        target.takeDamage(magicDamage);
    }
    
    @Override
    public String getHeroType() {
        return "Mage";
    }
}


