package strategy;

/**
 * Strategy Pattern: Concrete strategy for magic attacks
 * Highest damage multiplier
 */
public class MagicAttackStrategy implements AttackStrategy {
    private static final double DAMAGE_MULTIPLIER = 1.8;
    
    @Override
    public int attack(String attackerName, int attackerPower) {
        int damage = (int) (attackerPower * DAMAGE_MULTIPLIER);
        System.out.println(attackerName + " uses MAGIC attack!");
        return damage;
    }
    
    @Override
    public String getStrategyName() {
        return "Magic";
    }
}


