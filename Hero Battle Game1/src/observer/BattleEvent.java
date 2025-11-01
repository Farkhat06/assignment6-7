package observer;


public class BattleEvent {
    private final EventType eventType;
    private final String heroName;
    private final String message;
    private final int value; // damage, health, etc.
    
    public enum EventType {
        ATTACK,
        HEALTH_CHANGE,
        DEATH,
        STRATEGY_CHANGE,
        BUFF_APPLIED,
        LEVEL_UP,
        CRITICAL_HIT
    }
    
    public BattleEvent(EventType eventType, String heroName, String message, int value) {
        this.eventType = eventType;
        this.heroName = heroName;
        this.message = message;
        this.value = value;
    }
    
    public EventType getEventType() {
        return eventType;
    }
    
    public String getHeroName() {
        return heroName;
    }
    
    public String getMessage() {
        return message;
    }
    
    public int getValue() {
        return value;
    }
}





