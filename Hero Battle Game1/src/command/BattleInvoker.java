package command;

import java.util.ArrayList;
import java.util.List;


public class BattleInvoker {
    private List<BattleCommand> commandHistory;
    
    public BattleInvoker() {
        this.commandHistory = new ArrayList<>();
    }

    public void executeCommand(BattleCommand command) {
        command.execute();
        commandHistory.add(command);
    }
    
    public void undoLastCommand() {
        if (commandHistory.isEmpty()) {
            System.out.println("No commands to undo");
            return;
        }
        
        BattleCommand lastCommand = commandHistory.remove(commandHistory.size() - 1);
        lastCommand.undo();
    }
    
    public List<BattleCommand> getCommandHistory() {
        return new ArrayList<>(commandHistory);
    }
    
    public void clearHistory() {
        commandHistory.clear();
    }
}


