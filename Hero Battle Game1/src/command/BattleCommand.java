package command;

public interface BattleCommand {
    void execute();
    void undo();
    String getDescription();
}



