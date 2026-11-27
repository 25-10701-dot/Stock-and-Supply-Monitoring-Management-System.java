import java.util.Scanner;

public abstract class UserSession {
    protected InventoryManager manager;
    protected Scanner scanner;

    public UserSession(InventoryManager manager, Scanner scanner) {
        this.manager = manager;
        this.scanner = scanner;
    }

    protected int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    protected String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty! Please try again.");
        }
    }

    protected void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    // Abstraction: Subclasses must implement their own login & menu flow
    protected abstract boolean authenticate();
    public abstract void startMenu();
}
