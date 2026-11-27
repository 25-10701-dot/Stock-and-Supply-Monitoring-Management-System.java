import java.util.ArrayList;
import java.util.Scanner;

public class StaffSession extends UserSession {

    public StaffSession(InventoryManager manager, Scanner scanner) {
        super(manager, scanner);
    }

    @Override
    protected boolean authenticate() {
        System.out.println("\n============================================");
        System.out.println("             STAFF ADMIN LOGIN              ");
        System.out.println("============================================");
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login successful! Welcome, Admin.");
            return true;
        } else {
            System.out.println("Invalid Admin Username or Password!");
            return false;
        }
    }

    @Override
    public void startMenu() {
        if (!authenticate()) {
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n============================================");
            System.out.println("          STAFF MENU (ADMIN PORTAL)         ");
            System.out.println("============================================");
            System.out.println("1. Add New Item");
            System.out.println("2. Add Stock");
            System.out.println("3. Edit Item");
            System.out.println("4. Remove Item");
            System.out.println("5. Search Item");
            System.out.println("6. View Inventory");
            System.out.println("7. Low / Out of Stock");
            System.out.println("8. Transaction History");
            System.out.println("9. Back to Main Menu");
            System.out.println("============================================");

            int choice = readInt("Choose an option (1-9): ");

            switch (choice) {
                case 1:
                    handleAddNewItem();
                    break;
                case 2:
                    handleAddStock();
                    break;
                case 3:
                    handleEditItem();
                    break;
                case 4:
                    handleRemoveItem();
                    break;
                case 5:
                    handleSearchItem();
                    break;
                case 6:
                    handleViewInventory();
                    break;
                case 7:
                    handleLowOrOutOfStock();
                    break;
                case 8:
                    handleTransactionHistory();
                    break;
                case 9:
                    running = false;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid option! Please choose 1 to 9.");
            }
        }
    }

    private void handleAddNewItem() {
        boolean adding = true;
        while (adding) {
            System.out.println("\n--- ADD NEW SUPPLY ITEM ---");
            String name = readNonEmptyString("Enter Item Name: ");
            if (manager.isDuplicateItem(name)) {
                System.out.println("Item \"" + name + "\" already exists! Use 'Add Stock' or 'Edit Item' instead.");
            } else {
                System.out.print("Enter Category (press Enter for 'General'): ");
                String category = scanner.nextLine().trim();
                if (category.isEmpty()) {
                    category = "General";
                }

                int stock;
                while (true) {
                    stock = readInt("Enter Initial Stock (pcs): ");
                    if (stock >= 0) break;
                    System.out.println("Initial stock cannot be negative!");
                }

                manager.addNewItem(new Item(name, category, stock));
                System.out.println("Item added successfully!");
            }

            while (true) {
                System.out.print("\nDo you want to add another item? (Yes/No): ");
                String again = scanner.nextLine().trim();
                if (again.equalsIgnoreCase("Yes") || again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("No") || again.equalsIgnoreCase("N")) {
                    adding = false;
                    break;
                } else {
                    System.out.println("Invalid input! Please enter Yes or No.");
                }
            }
        }
    }

    private void handleAddStock() {
        ArrayList<Item> inventory = manager.getInventory();
        if (inventory.isEmpty()) {
            System.out.println("\nInventory is currently empty.");
            pause();
            return;
        }

        boolean restocking = true;
        while (restocking) {
            System.out.println("\n--- ADD STOCK (REPLENISH) ---");
            displayNumberedItems(inventory);
            int itemNum = readInt("Select item number to restock (0 to cancel): ");
            if (itemNum == 0) {
                System.out.println("Restock cancelled.");
                return;
            }

            if (itemNum < 1 || itemNum > inventory.size()) {
                System.out.println("Invalid item selection!");
            } else {
                int qty;
                while (true) {
                    qty = readInt("Enter quantity to add (pcs): ");
                    if (qty > 0) break;
                    System.out.println("Quantity must be greater than 0!");
                }

                manager.restockItem(itemNum - 1, qty);
                System.out.println("Stock added successfully!");
            }

            while (true) {
                System.out.print("\nDo you want to add stock to another item? (Yes/No): ");
                String again = scanner.nextLine().trim();
                if (again.equalsIgnoreCase("Yes") || again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("No") || again.equalsIgnoreCase("N")) {
                    restocking = false;
                    break;
                } else {
                    System.out.println("Invalid input! Please enter Yes or No.");
                }
            }
        }
    }

    private void handleEditItem() {
        ArrayList<Item> inventory = manager.getInventory();
        if (inventory.isEmpty()) {
            System.out.println("\nInventory is currently empty.");
            pause();
            return;
        }

        boolean editing = true;
        while (editing) {
            System.out.println("\n--- EDIT SUPPLY ITEM ---");
            displayNumberedItems(inventory);
            int itemNum = readInt("Select item number to edit (0 to cancel): ");
            if (itemNum == 0) {
                System.out.println("Edit cancelled.");
                return;
            }

            if (itemNum < 1 || itemNum > inventory.size()) {
                System.out.println("Invalid item selection!");
            } else {
                int index = itemNum - 1;
                Item current = inventory.get(index);

                System.out.println("\nEditing: " + current.getName() + " [" + current.getCategory() + "] (" + current.getStock() + " pcs)");
                System.out.println("(Press Enter to keep the current value)");

                // 1. Edit Item Name
                System.out.print("New Item Name [" + current.getName() + "]: ");
                String newName = scanner.nextLine().trim();
                if (newName.isEmpty()) {
                    newName = current.getName();
                }

                if (!newName.equalsIgnoreCase(current.getName()) && manager.isDuplicateItemExcludingIndex(newName, index)) {
                    System.out.println("Another item named \"" + newName + "\" already exists! Edit cancelled.");
                } else {
                    // 2. Edit Category
                    System.out.print("New Category [" + current.getCategory() + "]: ");
                    String newCategory = scanner.nextLine().trim();
                    if (newCategory.isEmpty()) {
                        newCategory = current.getCategory();
                    }

                    // 3. Edit Quantity / Stock
                    int newStock = current.getStock();
                    while (true) {
                        System.out.print("New Quantity / Stock in pcs [" + current.getStock() + "]: ");
                        String stockInput = scanner.nextLine().trim();
                        if (stockInput.isEmpty()) {
                            break;
                        }
                        try {
                            int parsed = Integer.parseInt(stockInput);
                            if (parsed < 0) {
                                System.out.println("Quantity cannot be negative!");
                            } else {
                                newStock = parsed;
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input! Please enter a valid number.");
                        }
                    }

                    manager.editItem(index, newName, newCategory, newStock);
                    System.out.println("Item updated successfully!");
                }
            }

            while (true) {
                System.out.print("\nDo you want to edit another item? (Yes/No): ");
                String again = scanner.nextLine().trim();
                if (again.equalsIgnoreCase("Yes") || again.equalsIgnoreCase("Y")) {
                    break;
                } else if (again.equalsIgnoreCase("No") || again.equalsIgnoreCase("N")) {
                    editing = false;
                    break;
                } else {
                    System.out.println("Invalid input! Please enter Yes or No.");
                }
            }
        }
    }

    private void handleRemoveItem() {
        System.out.println("\n--- REMOVE SUPPLY ITEM ---");
        ArrayList<Item> inventory = manager.getInventory();
        if (inventory.isEmpty()) {
            System.out.println("Inventory is currently empty.");
            pause();
            return;
        }

        displayNumberedItems(inventory);
        int itemNum = readInt("Select item number to remove (0 to cancel): ");
        if (itemNum == 0) return;

        if (itemNum < 1 || itemNum > inventory.size()) {
            System.out.println("Invalid item selection!");
            pause();
            return;
        }

        String targetName = inventory.get(itemNum - 1).getName();
        System.out.print("Are you sure you want to remove \"" + targetName + "\"? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            String removed = manager.removeItem(itemNum - 1);
            System.out.println(removed + " removed successfully!");
        } else {
            System.out.println("Removal cancelled.");
        }
        pause();
    }

    private void handleSearchItem() {
        System.out.println("\n--- SEARCH INVENTORY ---");
        String keyword = readNonEmptyString("Enter item name or category keyword: ");
        ArrayList<Item> results = manager.searchItems(keyword);

        if (results.isEmpty()) {
            System.out.println("No matching items found for \"" + keyword + "\".");
        } else {
            printItemTable(results);
        }
        pause();
    }

    private void handleViewInventory() {
        System.out.println("\n--- ACTIVE INVENTORY (STOCK > 0) ---");
        ArrayList<Item> available = manager.getAvailableItems();
        if (available.isEmpty()) {
            System.out.println("No available items in stock.");
        } else {
            printItemTable(available);
        }
        pause();
    }

    private void handleLowOrOutOfStock() {
        System.out.println("\n--- LOW STOCK / OUT OF STOCK REPORT (<= 5 PCS) ---");
        ArrayList<Item> lowItems = manager.getLowOrOutOfStockItems();
        if (lowItems.isEmpty()) {
            System.out.println("All items have sufficient stock!");
        } else {
            printItemTable(lowItems);
        }
        pause();
    }

    private void handleTransactionHistory() {
        System.out.println("\n--- TRANSACTION HISTORY LOG ---");
        ArrayList<Transaction> logs = manager.getHistory();
        if (logs.isEmpty()) {
            System.out.println("No transaction records yet.");
        } else {
            for (int i = 0; i < logs.size(); i++) {
                System.out.println((i + 1) + ". " + logs.get(i).getFormattedRecord());
            }
        }
        pause();
    }

    private void displayNumberedItems(ArrayList<Item> items) {
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.printf("%d. %-22s | %-16s | %d pcs (%s)%n",
                    (i + 1), item.getName(), item.getCategory(), item.getStock(), item.getStatus());
        }
    }

    private void printItemTable(ArrayList<Item> items) {
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-4s | %-22s | %-16s | %-10s | %-12s%n", "#", "Item Name", "Category", "Stock", "Status");
        System.out.println("-----------------------------------------------------------------------");
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            System.out.printf("%-4d | %-22s | %-16s | %-10s | %-12s%n",
                    (i + 1), item.getName(), item.getCategory(), item.getStock() + " pcs", item.getStatus());
        }
        System.out.println("-----------------------------------------------------------------------");
    }
}
