package hero;

import observer.BattleEvent;
import observer.BattleObserver;
import strategy.AttackStrategy;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Hero {
    private static final Random random = new Random();
    private static final int CRITICAL_HIT_CHANCE = 20;
    private static final int CRITICAL_DAMAGE_MULTIPLIER = 2;
    private static final int EXP_PER_LEVEL = 100;
    private static final int HEALTH_BONUS_PER_LEVEL = 20;
    private static final int ATTACK_BONUS_PER_LEVEL = 5;
    private static final int DEFENSE_BONUS_PER_LEVEL = 2;
    
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int attackPower;
    protected int defense;
    protected boolean isAlive;
    protected AttackStrategy attackStrategy;
    protected List<BattleObserver> observers;
    protected int level;
    protected int experience;
    protected int x;
    protected int y;
    
    public Hero(String name, int health, int attackPower, int defense) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.attackPower = attackPower;
        this.defense = defense;
        this.isAlive = true;
        this.observers = new ArrayList<>();
        this.level = 1;
        this.experience = 0;
        this.x = 0;
        this.y = 0;
    }
    
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public boolean move(int newX, int newY, int mapWidth, int mapHeight) {
        if (isValidPosition(newX, newY, mapWidth, mapHeight)) {
            this.x = newX;
            this.y = newY;
            return true;
        }
        return false;
    }
    
    private boolean isValidPosition(int x, int y, int mapWidth, int mapHeight) {
        return x >= 0 && x < mapWidth && y >= 0 && y < mapHeight;
    }
    
    // Observer Pattern: Register/Remove observers
    public void registerObserver(BattleObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(BattleObserver observer) {
        observers.remove(observer);
    }
    
    protected void notifyObservers(BattleEvent event) {
        for (BattleObserver observer : observers) {
            observer.update(event);
        }
    }
    
    // Strategy Pattern: Set attack strategy
    public void setAttackStrategy(AttackStrategy strategy) {
        this.attackStrategy = strategy;
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.STRATEGY_CHANGE,
            name,
            "Changed strategy to " + strategy.getStrategyName(),
            0
        ));
    }
    
    public AttackStrategy getAttackStrategy() {
        return attackStrategy;
    }
    
    // Combat methods
    public void attackTarget(Hero target) {
        if (!canAttack(target)) {
            return;
        }
        
        notifyAttackEvent(target);
        int damage = calculateDamage();
        target.takeDamage(damage);
    }
    
    private boolean canAttack(Hero target) {
        if (!isAlive) {
            System.out.println(name + " cannot attack (defeated)");
            return false;
        }
        if (!target.isAlive()) {
            System.out.println(target.getName() + " is already defeated");
            return false;
        }
        return true;
    }
    
    private void notifyAttackEvent(Hero target) {
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.ATTACK,
            name,
            "Attacks " + target.getName(),
            0
        ));
    }
    
    private int calculateDamage() {
        int baseDamage = attackStrategy.attack(name, attackPower);
        
        if (isCriticalHit()) {
            baseDamage *= CRITICAL_DAMAGE_MULTIPLIER;
            notifyCriticalHit(baseDamage);
        }
        
        return baseDamage;
    }
    
    private boolean isCriticalHit() {
        return random.nextInt(100) < CRITICAL_HIT_CHANCE;
    }
    
    private void notifyCriticalHit(int damage) {
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.CRITICAL_HIT,
            name,
            "CRITICAL HIT!",
            damage
        ));
    }
    
    public void takeDamage(int damage) {
        int actualDamage = calculateActualDamage(damage);
        health -= actualDamage;
        
        notifyDamageEvent(actualDamage);
        displayDamage(actualDamage);
        
        if (health <= 0) {
            die();
        }
    }
    
    private int calculateActualDamage(int damage) {
        return Math.max(0, damage - defense);
    }
    
    private void notifyDamageEvent(int actualDamage) {
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.HEALTH_CHANGE,
            name,
            "Takes " + actualDamage + " damage",
            -actualDamage
        ));
    }
    
    private void displayDamage(int actualDamage) {
        System.out.println(name + " takes " + actualDamage + 
            " damage. HP: " + Math.max(0, health) + "/" + maxHealth);
    }
    
    public void heal(int amount) {
        if (!isAlive) return;
        
        int actualHeal = calculateActualHeal(amount);
        health += actualHeal;
        
        notifyHealEvent(actualHeal);
        displayHeal(actualHeal);
    }
    
    private int calculateActualHeal(int amount) {
        return Math.min(amount, maxHealth - health);
    }
    
    private void notifyHealEvent(int actualHeal) {
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.HEALTH_CHANGE,
            name,
            "Heals " + actualHeal + " HP",
            actualHeal
        ));
    }
    
    private void displayHeal(int actualHeal) {
        System.out.println(name + " heals " + actualHeal + 
            " HP. HP: " + health + "/" + maxHealth);
    }
    
    private void die() {
        isAlive = false;
        health = 0;
        
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.DEATH,
            name,
            "Defeated!",
            0
        ));
        
        System.out.println(name + " DEFEATED!");
    }
    
    public void gainExperience(int exp) {
        experience += exp;
        if (shouldLevelUp()) {
            levelUp();
        }
    }
    
    private boolean shouldLevelUp() {
        return experience >= level * EXP_PER_LEVEL;
    }
    
    private void levelUp() {
        level++;
        experience = 0;
        applyLevelUpBonuses();
        
        notifyObservers(new BattleEvent(
            BattleEvent.EventType.LEVEL_UP,
            name,
            "Reached level " + level,
            level
        ));
        
        System.out.println(name + " LEVEL UP! Level " + level);
    }
    
    private void applyLevelUpBonuses() {
        maxHealth += HEALTH_BONUS_PER_LEVEL;
        health = maxHealth;
        attackPower += ATTACK_BONUS_PER_LEVEL;
        defense += DEFENSE_BONUS_PER_LEVEL;
    }

    public String getName() {
        return name;
    }
    
    public int getHealth() {
        return health;
    }
    
    public int getMaxHealth() {
        return maxHealth;
    }
    
    public int getAttackPower() {
        return attackPower;
    }
    
    public int getDefense() {
        return defense;
    }
    
    public boolean isAlive() {
        return isAlive;
    }
    
    public int getLevel() {
        return level;
    }
    

    public abstract void useSpecialAbility(Hero target);
    
    public abstract String getHeroType();
    
}


