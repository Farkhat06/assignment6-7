package decorator;

import hero.Hero;
import observer.BattleObserver;
import strategy.AttackStrategy;


public abstract class HeroDecorator extends Hero {
    protected Hero decoratedHero;
    
    public HeroDecorator(Hero hero) {
        super(hero.getName(), hero.getHealth(), hero.getAttackPower(), hero.getDefense());
        this.decoratedHero = hero;
    }
    
    @Override
    public void attackTarget(Hero target) {
        decoratedHero.attackTarget(target);
    }
    
    @Override
    public void useSpecialAbility(Hero target) {
        decoratedHero.useSpecialAbility(target);
    }
    
    @Override
    public String getHeroType() {
        return decoratedHero.getHeroType();
    }
    
    @Override
    public void registerObserver(BattleObserver observer) {
        decoratedHero.registerObserver(observer);
    }
    
    @Override
    public void removeObserver(BattleObserver observer) {
        decoratedHero.removeObserver(observer);
    }
    
    @Override
    public void setAttackStrategy(AttackStrategy strategy) {
        decoratedHero.setAttackStrategy(strategy);
    }
    
    @Override
    public AttackStrategy getAttackStrategy() {
        return decoratedHero.getAttackStrategy();
    }
    
    @Override
    public String getName() {
        return decoratedHero.getName();
    }
    
    @Override
    public int getHealth() {
        return decoratedHero.getHealth();
    }
    
    @Override
    public int getMaxHealth() {
        return decoratedHero.getMaxHealth();
    }
    
    @Override
    public boolean isAlive() {
        return decoratedHero.isAlive();
    }
    
    @Override
    public int getLevel() {
        return decoratedHero.getLevel();
    }
    
    @Override
    public int getAttackPower() {
        return decoratedHero.getAttackPower();
    }
    
    @Override
    public int getDefense() {
        return decoratedHero.getDefense();
    }
    
    @Override
    public void takeDamage(int damage) {
        decoratedHero.takeDamage(damage);
    }
    
    @Override
    public void heal(int amount) {
        decoratedHero.heal(amount);
    }
    
    @Override
    public void gainExperience(int exp) {
        decoratedHero.gainExperience(exp);
    }
    
    @Override
    public int getX() {
        return decoratedHero.getX();
    }
    
    @Override
    public int getY() {
        return decoratedHero.getY();
    }
    
    @Override
    public void setPosition(int x, int y) {
        decoratedHero.setPosition(x, y);
    }
    
    @Override
    public boolean move(int newX, int newY, int mapWidth, int mapHeight) {
        return decoratedHero.move(newX, newY, mapWidth, mapHeight);
    }
}

