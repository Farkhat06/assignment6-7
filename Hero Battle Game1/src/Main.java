import command.AttackCommand;
import command.BattleInvoker;
import command.SpecialAbilityCommand;
import factory.HeroFactory;
import hero.Hero;
import singleton.GameManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static GameManager gm = GameManager.getInstance();
    static BattleInvoker bi = new BattleInvoker();
    
    public static void main(String[] args) {
        System.out.println("=== HERO BATTLE GAME ===");
        
        while (true) {
            System.out.println("\n1. New Game");
            System.out.println("2. Quick Battle");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            if (choice == 1) {
                startNewGame();
            } else if (choice == 2) {
                startQuickBattle();
            } else {
                break;
            }
        }
    }
    
    static void startNewGame() {
        gm.reset();
        
        System.out.println("\nChoose Hero Type:");
        System.out.println("1. Warrior  2. Mage  3. Archer");
        System.out.print("Choice: ");
        int type = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        if (name.trim().isEmpty()) name = "Player";
        
        HeroFactory.HeroType heroType;
        if (type == 1) heroType = HeroFactory.HeroType.WARRIOR;
        else if (type == 2) heroType = HeroFactory.HeroType.MAGE;
        else heroType = HeroFactory.HeroType.ARCHER;
        
        Hero player = HeroFactory.createHero(heroType, name);
        gm.registerHero(player);
        
        System.out.print("Number of enemies (1-3): ");
        int enemyCount = sc.nextInt();
        sc.nextLine();
        if (enemyCount < 1) enemyCount = 1;
        if (enemyCount > 3) enemyCount = 3;
        
        List<Hero> enemies = new ArrayList<>();
        for (int i = 1; i <= enemyCount; i++) {
            Hero enemy = HeroFactory.createRandomHero("Enemy" + i);
            gm.registerHero(enemy);
            enemies.add(enemy);
        }
        
        gm.startGame();
        
        while (player.isAlive() && enemies.stream().anyMatch(Hero::isAlive)) {
            gm.nextRound();
            System.out.println("\n==========================================");
            
            System.out.println("\n" + player.getName() + " (" + player.getHeroType() + ")");
            System.out.println("  HP: " + player.getHealth() + "/" + player.getMaxHealth());
            System.out.println("  Level: " + player.getLevel());
            
            System.out.println("\nEnemies:");
            for (int i = 0; i < enemies.size(); i++) {
                Hero e = enemies.get(i);
                if (e.isAlive()) {
                    System.out.println((i + 1) + ". " + e.getName() + " (" + e.getHeroType() + ")");
                    System.out.println("   HP: " + e.getHealth() + "/" + e.getMaxHealth());
                }
            }
            
            if (player.isAlive()) {
                System.out.println("\nActions:");
                System.out.println("1 - Attack");
                System.out.println("2 - Special Ability");
                System.out.print("Action: ");
                
                int action = sc.nextInt();
                sc.nextLine();
                
                if (action == 1) {
                    System.out.println("\nSelect target:");
                    List<Hero> aliveEnemies = new ArrayList<>();
                    for (Hero e : enemies) {
                        if (e.isAlive()) {
                            aliveEnemies.add(e);
                            System.out.println(aliveEnemies.size() + ". " + e.getName() + 
                                " (HP: " + e.getHealth() + ")");
                        }
                    }
                    if (!aliveEnemies.isEmpty()) {
                        System.out.print("Choice: ");
                        int ch = sc.nextInt();
                        sc.nextLine();
                        if (ch >= 1 && ch <= aliveEnemies.size()) {
                            bi.executeCommand(new AttackCommand(player, aliveEnemies.get(ch - 1)));
                        }
                    }
                } else if (action == 2) {
                    System.out.println("\nSelect target:");
                    List<Hero> aliveEnemies = new ArrayList<>();
                    for (Hero e : enemies) {
                        if (e.isAlive()) {
                            aliveEnemies.add(e);
                            System.out.println(aliveEnemies.size() + ". " + e.getName() + 
                                " (HP: " + e.getHealth() + ")");
                        }
                    }
                    if (!aliveEnemies.isEmpty()) {
                        System.out.print("Choice: ");
                        int ch = sc.nextInt();
                        sc.nextLine();
                        if (ch >= 1 && ch <= aliveEnemies.size()) {
                            bi.executeCommand(new SpecialAbilityCommand(player, aliveEnemies.get(ch - 1)));
                        }
                    }
                }
            }
            
            for (Hero e : enemies) {
                if (!e.isAlive() || !player.isAlive()) continue;
                
                if (Math.random() < 0.7) {
                    bi.executeCommand(new AttackCommand(e, player));
                } else {
                    bi.executeCommand(new SpecialAbilityCommand(e, player));
                }
            }
        }
        
        gm.endGame();
        System.out.println("\nPress Enter to continue...");
        sc.nextLine();
    }
    
    static void startQuickBattle() {
        gm.reset();
        
        System.out.println("\n=== QUICK BATTLE ===");
        System.out.println("Starting quick battle with random heroes...");
        
        Hero player = HeroFactory.createRandomHero("Player");
        Hero enemy = HeroFactory.createRandomHero("Enemy");
        
        gm.registerHero(player);
        gm.registerHero(enemy);
        
        List<Hero> enemies = new ArrayList<>();
        enemies.add(enemy);
        
        gm.startGame();
        
        while (player.isAlive() && enemies.stream().anyMatch(Hero::isAlive)) {
            gm.nextRound();
            System.out.println("\n==========================================");
            
            System.out.println("\n" + player.getName() + " (" + player.getHeroType() + ")");
            System.out.println("  HP: " + player.getHealth() + "/" + player.getMaxHealth());
            System.out.println("  Level: " + player.getLevel());
            
            System.out.println("\nEnemies:");
            for (int i = 0; i < enemies.size(); i++) {
                Hero e = enemies.get(i);
                if (e.isAlive()) {
                    System.out.println((i + 1) + ". " + e.getName() + " (" + e.getHeroType() + ")");
                    System.out.println("   HP: " + e.getHealth() + "/" + e.getMaxHealth());
                }
            }
            
            if (player.isAlive()) {
                System.out.println("\nActions:");
                System.out.println("1 - Attack");
                System.out.println("2 - Special Ability");
                System.out.print("Action: ");
                
                int action = sc.nextInt();
                sc.nextLine();
                
                if (action == 1) {
                    System.out.println("\nSelect target:");
                    List<Hero> aliveEnemies = new ArrayList<>();
                    for (Hero e : enemies) {
                        if (e.isAlive()) {
                            aliveEnemies.add(e);
                            System.out.println(aliveEnemies.size() + ". " + e.getName() + 
                                " (HP: " + e.getHealth() + ")");
                        }
                    }
                    if (!aliveEnemies.isEmpty()) {
                        System.out.print("Choice: ");
                        int ch = sc.nextInt();
                        sc.nextLine();
                        if (ch >= 1 && ch <= aliveEnemies.size()) {
                            bi.executeCommand(new AttackCommand(player, aliveEnemies.get(ch - 1)));
                        }
                    }
                } else if (action == 2) {
                    System.out.println("\nSelect target:");
                    List<Hero> aliveEnemies = new ArrayList<>();
                    for (Hero e : enemies) {
                        if (e.isAlive()) {
                            aliveEnemies.add(e);
                            System.out.println(aliveEnemies.size() + ". " + e.getName() + 
                                " (HP: " + e.getHealth() + ")");
                        }
                    }
                    if (!aliveEnemies.isEmpty()) {
                        System.out.print("Choice: ");
                        int ch = sc.nextInt();
                        sc.nextLine();
                        if (ch >= 1 && ch <= aliveEnemies.size()) {
                            bi.executeCommand(new SpecialAbilityCommand(player, aliveEnemies.get(ch - 1)));
                        }
                    }
                }
            }
            
            for (Hero e : enemies) {
                if (!e.isAlive() || !player.isAlive()) continue;
                
                if (Math.random() < 0.7) {
                    bi.executeCommand(new AttackCommand(e, player));
                } else {
                    bi.executeCommand(new SpecialAbilityCommand(e, player));
                }
            }
        }
        
        gm.endGame();
        System.out.println("\nPress Enter to continue...");
        sc.nextLine();
    }
}
