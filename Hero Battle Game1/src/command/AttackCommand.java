package command;

import hero.Hero;

/**
 * Command Pattern: Encapsulates attack action
 * Stores state for undo functionality
 */
public class AttackCommand implements BattleCommand {
    private Hero attacker;
    private Hero target;
    private int previousHealth;
    
    public AttackCommand(Hero attacker, Hero target) {
        this.attacker = attacker;
        this.target = target;
    }
    
    @Override
    public void execute() {
        previousHealth = target.getHealth();
        attacker.attackTarget(target);
    }
    
    @Override
    public void undo() {
        int healthDifference = previousHealth - target.getHealth();
        if (healthDifference > 0) {
            target.heal(healthDifference);
            System.out.println("Undo: " + target.getName() + " health restored");
        }
    }
    
    @Override
    public String getDescription() {
        return attacker.getName() + " attacks " + target.getName();
    }
}


