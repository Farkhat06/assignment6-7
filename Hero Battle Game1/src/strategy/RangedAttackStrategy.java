package strategy;

/**
 * Strategy Pattern: Concrete strategy for ranged attacks
 * Balanced damage, safe distance combat
 */
public class RangedAttackStrategy implements AttackStrategy {
    private static final double DAMAGE_MULTIPLIER = 1.2;
    
    @Override
    public int attack(String attackerName, int attackerPower) {
        int damage = (int) (attackerPower * DAMAGE_MULTIPLIER);
        System.out.println(attackerName + " uses RANGED attack!");
        return damage;
    }
    
    @Override
    public String getStrategyName() {
        return "Ranged";
    }
}


