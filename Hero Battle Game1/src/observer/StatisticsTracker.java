package observer;

import java.util.HashMap;
import java.util.Map;


public class StatisticsTracker implements BattleObserver {
    private final Map<String, Integer> damageDealt = new HashMap<>();
    private final Map<String, Integer> damageTaken = new HashMap<>();
    private final Map<String, Integer> attackCount = new HashMap<>();
    
    @Override
    public void update(BattleEvent event) {
        String hero = event.getHeroName();
        
        switch (event.getEventType()) {
            case ATTACK:
                attackCount.put(hero, attackCount.getOrDefault(hero, 0) + 1);
                break;
            case HEALTH_CHANGE:
                if (event.getValue() < 0) {
                    damageTaken.put(hero, damageTaken.getOrDefault(hero, 0) + Math.abs(event.getValue()));
                }
                break;
        }
    }
    
    public void displayStatistics() {
        System.out.println("\n--- Statistics ---");
        
        if (!attackCount.isEmpty()) {
            System.out.println("Attacks:");
            attackCount.forEach((hero, count) -> 
                System.out.println("  " + hero + ": " + count));
        }
        
        if (!damageTaken.isEmpty()) {
            System.out.println("Damage Taken:");
            damageTaken.forEach((hero, damage) -> 
                System.out.println("  " + hero + ": " + damage + " HP"));
        }
    }
}


