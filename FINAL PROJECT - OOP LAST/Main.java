import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();

        // Polymorphic reference
        UserSession session;

        boolean running = true;
        while (running) {
            System.out.println("\n============================================");
            System.out.println("      STOCK & SUPPLY MONITORING SYSTEM      ");
            System.out.println("============================================");
            System.out.println("1. Staff Menu (Admin)");
            System.out.println("2. Get Supplies (Employee)");
            System.out.println("3. Exit");
            System.out.println("============================================");
            System.out.print("Choose an option (1-3): ");

            String input = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter 1, 2, or 3.");
                continue;
            }

            switch (choice) {
                case 1:
                    session = new StaffSession(manager, scanner);
                    session.startMenu(); // Runtime Polymorphism
                    break;
                case 2:
                    session = new RequesterSession(manager, scanner);
                    session.startMenu(); // Runtime Polymorphism
                    break;
                case 3:
                    running = false;
                    System.out.println("All records saved. Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid option! Please choose 1 to 3.");
            }
        }

        scanner.close();
    }
}
