package battle;

import hero.Hero;
import java.util.List;

public class BattleMap {
    private static final int WIDTH = 20;
    private static final int HEIGHT = 15;
    private char[][] map;
    
    public BattleMap() {
        map = new char[HEIGHT][WIDTH];
        clearMap();
    }
    
    public void clearMap() {
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                map[i][j] = '.';
            }
        }
    }
    
    public void placeHero(Hero hero, int x, int y) {
        if (isValidPosition(x, y)) {
            char symbol = getHeroSymbol(hero);
            map[y][x] = symbol;
        }
    }
    
    private char getHeroSymbol(Hero hero) {
        String type = hero.getHeroType();
        if (type.equals("Warrior")) return 'W';
        if (type.equals("Mage")) return 'M';
        if (type.equals("Archer")) return 'A';
        return 'H';
    }
    
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }
    
    public boolean isPositionEmpty(int x, int y, List<Hero> allHeroes) {
        if (!isValidPosition(x, y)) return false;
        
        for (Hero hero : allHeroes) {
            if (hero.getX() == x && hero.getY() == y) {
                return false;
            }
        }
        return true;
    }
    
    public void display(List<Hero> heroes) {
        clearMap();
        
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                placeHero(hero, hero.getX(), hero.getY());
            }
        }
        
        System.out.println("\n" + "=".repeat(WIDTH + 4));
        System.out.print("   ");
        for (int i = 0; i < WIDTH; i++) {
            System.out.print(i % 10);
        }
        System.out.println();
        
        for (int i = 0; i < HEIGHT; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < WIDTH; j++) {
                System.out.print(map[i][j]);
            }
            System.out.println();
        }
        System.out.println("=".repeat(WIDTH + 4));
        
        System.out.println("\nLegend:");
        System.out.println("W = Warrior, M = Mage, A = Archer");
        System.out.println(". = Empty");
        
        System.out.println("\nHero Positions:");
        for (Hero hero : heroes) {
            if (hero.isAlive()) {
                System.out.println(hero.getName() + " (" + hero.getHeroType() + ") at (" + 
                    hero.getX() + ", " + hero.getY() + ")");
            }
        }
    }
    
    public double getDistance(Hero hero1, Hero hero2) {
        int dx = hero1.getX() - hero2.getX();
        int dy = hero1.getY() - hero2.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
}




