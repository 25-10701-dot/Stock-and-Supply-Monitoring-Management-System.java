import java.util.ArrayList;
import java.util.Scanner;

public class RequesterSession extends UserSession {

    public RequesterSession(InventoryManager manager, Scanner scanner) {
        super(manager, scanner);
    }

    @Override
    protected boolean authenticate() {
        System.out.println("\n============================================");
        System.out.println("           EMPLOYEE SUPPLY LOGIN            ");
        System.out.println("============================================");
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (username.equals("staff101") && password.equals("12345678")) {
            System.out.println("Login successful! Welcome.");
            return true;
        } else {
            System.out.println("Invalid Username or Password!");
            return false;
        }
    }

    @Override
    public void startMenu() {
        if (!authenticate()) {
            return;
        }

        boolean requesting = true;
        while (requesting) {
            ArrayList<Item> availableItems = manager.getAvailableItems();
            if (availableItems.isEmpty()) {
                System.out.println("\nNo available supplies in inventory at the moment.");
            } else {
                System.out.println("\n============================================");
                System.out.println("        AVAILABLE SUPPLIES BY CATEGORY      ");
                System.out.println("============================================");

                // Collect unique categories
                ArrayList<String> categories = new ArrayList<>();
                for (Item item : availableItems) {
                    boolean exists = false;
                    for (String cat : categories) {
                        if (cat.equalsIgnoreCase(item.getCategory())) {
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) {
                        categories.add(item.getCategory());
                    }
                }

                // Ordered list matching displayed numbers
                ArrayList<Item> orderedSelectable = new ArrayList<>();
                int displayNum = 1;
                for (String category : categories) {
                    System.out.println("\n[" + category.toUpperCase() + "]");
                    for (Item item : availableItems) {
                        if (item.getCategory().equalsIgnoreCase(category)) {
                            orderedSelectable.add(item);
                            System.out.printf("  %d. %-24s (%d pcs available)%n",
                                    displayNum++, item.getName(), item.getStock());
                        }
                    }
                }

                System.out.println("============================================");
                int choice = readInt("Select item number to request (0 to cancel): ");
                if (choice == 0) {
                    System.out.println("Request cancelled.");
                } else if (choice < 1 || choice > orderedSelectable.size()) {
                    System.out.println("Invalid selection!");
                } else {
                    Item selectedItem = orderedSelectable.get(choice - 1);

                    System.out.println("\n--- EMPLOYEE REQUISITION DETAILS ---");
                    String fullName = readNonEmptyString("Employee Full Name: ");
                    String employeeId = readNonEmptyString("Employee / Company ID: ");
                    String department = readNonEmptyString("Department (e.g., IT, HR): ");

                    int qty;
                    while (true) {
                        qty = readInt("Quantity Needed (pcs): ");
                        if (qty <= 0) {
                            System.out.println("Quantity must be greater than 0!");
                        } else if (qty > selectedItem.getStock()) {
                            System.out.println("Insufficient stock! Available: " + selectedItem.getStock() + " pcs");
                        } else {
                            break;
                        }
                    }

                    int actualIndex = manager.getInventory().indexOf(selectedItem);
                    RequesterDetails requester = new RequesterDetails(fullName, employeeId, department);

                    if (manager.releaseSupply(actualIndex, qty, requester)) {
                        printReceipt(selectedItem, qty, requester);
                    }
                }
            }

            // Hindi magla-log out hangga't hindi "No" ang sagot ng user
            while (true) {
                System.out.print("\nDo you want to request another supply? (Yes/No): ");
                String again = scanner.nextLine().trim();
                if (again.equalsIgnoreCase("Yes") || again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("No") || again.equalsIgnoreCase("N")) {
                    requesting = false;
                    System.out.println("Logging out... Returning to Main Menu.");
                    break;
                } else {
                    System.out.println("Invalid input! Please enter Yes or No.");
                }
            }
        }
    }

    private void printReceipt(Item item, int qty, RequesterDetails requester) {
        String statusAlert = item.getStock() == 0 ? "OUT OF STOCK" : (item.getStock() <= 5 ? "LOW STOCK ALERT" : "AVAILABLE");
        System.out.println("\n============================================");
        System.out.println("            SUPPLY RELEASE SLIP             ");
        System.out.println("============================================");
        System.out.println("Item Released   : " + item.getName() + " (" + qty + " pcs)");
        System.out.println("Category        : " + item.getCategory());
        System.out.println("Requested By    : " + requester.getFullName());
        System.out.println("Employee ID     : " + requester.getEmployeeId());
        System.out.println("Department      : " + requester.getDepartment());
        System.out.println("Remaining Stock : " + item.getStock() + " pcs");
        System.out.println("Stock Status    : " + statusAlert);
        System.out.println("============================================");
    }
}
