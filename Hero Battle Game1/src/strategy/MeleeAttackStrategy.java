package strategy;

/**
 * Strategy Pattern: Concrete strategy for melee attacks
 * High damage, close range combat
 */
public class MeleeAttackStrategy implements AttackStrategy {
    private static final double DAMAGE_MULTIPLIER = 1.5;
    
    @Override
    public int attack(String attackerName, int attackerPower) {
        int damage = (int) (attackerPower * DAMAGE_MULTIPLIER);
        System.out.println(attackerName + " uses MELEE attack!");
        return damage;
    }
    
    @Override
    public String getStrategyName() {
        return "Melee";
    }
}


