package singleton;

import hero.Hero;
import observer.BattleLogger;
import observer.GameAnnouncer;
import observer.StatisticsTracker;
import java.util.ArrayList;
import java.util.List;


public class GameManager {
    private static GameManager instance;
    private List<Hero> allHeroes;
    private BattleLogger logger;
    private GameAnnouncer announcer;
    private StatisticsTracker statisticsTracker;
    private int roundNumber;
    private boolean gameActive;
    
    private GameManager() {
        this.allHeroes = new ArrayList<>();
        this.logger = new BattleLogger();
        this.announcer = new GameAnnouncer();
        this.statisticsTracker = new StatisticsTracker();
        this.roundNumber = 0;
        this.gameActive = false;
    }
    
    public static GameManager getInstance() {
        if (instance == null) {
            synchronized (GameManager.class) {
                if (instance == null) {
                    instance = new GameManager();
                }
            }
        }
        return instance;
    }
    
    public void registerHero(Hero hero) {
        allHeroes.add(hero);
        hero.registerObserver(logger);
        hero.registerObserver(announcer);
        hero.registerObserver(statisticsTracker);
    }
    
    public void startGame() {
        gameActive = true;
        roundNumber = 0;
    }
    
    public void endGame() {
        gameActive = false;
        displayFinalResults();
    }
    
    public void nextRound() {
        roundNumber++;
        System.out.println("\nRound " + roundNumber);
    }
    
    private void displayFinalResults() {
        statisticsTracker.displayStatistics();
        
        System.out.println("\nFinal Results:");
        for (Hero hero : allHeroes) {
            String status = hero.isAlive() ? "Alive" : "Defeated";
            System.out.println(hero.getName() + " | Level: " + hero.getLevel() + 
                " | " + status + " | HP: " + hero.getHealth() + "/" + hero.getMaxHealth());
        }
    }
    
    public List<Hero> getAllHeroes() {
        return new ArrayList<>(allHeroes);
    }
    
    public List<Hero> getAliveHeroes() {
        List<Hero> alive = new ArrayList<>();
        for (Hero hero : allHeroes) {
            if (hero.isAlive()) {
                alive.add(hero);
            }
        }
        return alive;
    }
    
    public boolean isGameActive() {
        return gameActive;
    }
    
    public int getRoundNumber() {
        return roundNumber;
    }
    
    public void reset() {
        allHeroes.clear();
        roundNumber = 0;
        gameActive = false;
        logger = new BattleLogger();
        announcer = new GameAnnouncer();
        statisticsTracker = new StatisticsTracker();
    }
}


