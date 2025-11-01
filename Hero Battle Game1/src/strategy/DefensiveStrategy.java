package strategy;


public class DefensiveStrategy implements AttackStrategy {
    private static final double DAMAGE_MULTIPLIER = 0.8;
    
    @Override
    public int attack(String attackerName, int attackerPower) {
        int damage = (int) (attackerPower * DAMAGE_MULTIPLIER);
        System.out.println(attackerName + " uses DEFENSIVE attack!");
        return damage;
    }
    
    @Override
    public String getStrategyName() {
        return "Defensive";
    }
}


