package hero;

import strategy.MeleeAttackStrategy;

public class Warrior extends Hero {
    private static final int WARRIOR_HEALTH = 150;
    private static final int WARRIOR_ATTACK = 25;
    private static final int WARRIOR_DEFENSE = 10;
    private static final int BERSERKER_ATTACK_BONUS = 15;
    private static final int BERSERKER_SELF_DAMAGE = 10;
    
    public Warrior(String name) {
        super(name, WARRIOR_HEALTH, WARRIOR_ATTACK, WARRIOR_DEFENSE);
        this.attackStrategy = new MeleeAttackStrategy();
    }
    
    @Override
    public void useSpecialAbility(Hero target) {
        if (!isAlive) {
            System.out.println(name + " cannot use ability (defeated)");
            return;
        }
        
        System.out.println(name + " uses BERSERKER RAGE!");
        
        int originalAttack = attackPower;
        attackPower += BERSERKER_ATTACK_BONUS;
        
        attackTarget(target);
        
        attackPower = originalAttack;
        takeDamage(BERSERKER_SELF_DAMAGE);
    }
    
    @Override
    public String getHeroType() {
        return "Warrior";
    }
}


