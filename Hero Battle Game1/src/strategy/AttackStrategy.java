package strategy;

/**
 * Strategy Pattern: Interface for different attack behaviors
 * Allows heroes to change attack strategies dynamically
 */
public interface AttackStrategy {
    int attack(String attackerName, int attackerPower);
    String getStrategyName();
}



