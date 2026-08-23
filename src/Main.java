//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import ui.UserInputManager;

public class Main {
    public static void main(String[] args) {
        UserInputManager inputManager = new UserInputManager();
        int userChoice = inputManager.promptUserForMode();

        if (userChoice == 1) {
            System.out.println("Starting simulation...");
            // TODO: Add questions about
        } else {
            System.out.println("Loading data from CSV file...");
            // TODO: Add reading
        }
    }
}
