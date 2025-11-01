package factory;

import hero.Archer;
import hero.Hero;
import hero.Mage;
import hero.Warrior;


public class HeroFactory {
    
    public enum HeroType {
        WARRIOR, MAGE, ARCHER
    }
    
    public static Hero createHero(HeroType type, String name) {
        switch (type) {
            case WARRIOR:
                return new Warrior(name);
            case MAGE:
                return new Mage(name);
            case ARCHER:
                return new Archer(name);
            default:
                throw new IllegalArgumentException("Unknown hero type: " + type);
        }
    }
    
    public static Hero createRandomHero(String name) {
        HeroType[] types = HeroType.values();
        HeroType randomType = types[(int) (Math.random() * types.length)];
        return createHero(randomType, name);
    }
}


