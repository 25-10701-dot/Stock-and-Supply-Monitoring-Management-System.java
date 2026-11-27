import java.io.*;
import java.util.ArrayList;

public class InventoryManager {
    private ArrayList<Item> inventory = new ArrayList<>();
    private ArrayList<Transaction> history = new ArrayList<>();
    private static final String INVENTORY_FILE = "inventory.txt";
    private static final String HISTORY_FILE = "history.txt";

    public InventoryManager() {
        loadInventory();
        loadHistory();
    }

    public ArrayList<Item> getInventory() {
        return inventory;
    }

    public ArrayList<Transaction> getHistory() {
        return history;
    }

    public boolean isDuplicateItem(String name) {
        for (Item item : inventory) {
            if (item.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean isDuplicateItemExcludingIndex(String name, int excludeIndex) {
        for (int i = 0; i < inventory.size(); i++) {
            if (i != excludeIndex && inventory.get(i).getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }

    public void addNewItem(Item item) {
        inventory.add(item);
        history.add(new Transaction("STAFF", "Added New Item: " + item.getName() + " [" + item.getCategory() + "] (" + item.getStock() + " pcs)"));
        saveInventory();
        saveHistory();
    }

    public void restockItem(int index, int qty) {
        Item item = inventory.get(index);
        item.addStock(qty);
        history.add(new Transaction("STAFF", "Added " + qty + " pcs to " + item.getName()));
        saveInventory();
        saveHistory();
    }

    public void editItem(int index, String newName, String newCategory, int newStock) {
        Item item = inventory.get(index);
        String oldSummary = item.getName() + " [" + item.getCategory() + ", " + item.getStock() + " pcs]";

        item.setName(newName);
        item.setCategory(newCategory);
        item.setStock(newStock);

        String newSummary = item.getName() + " [" + item.getCategory() + ", " + item.getStock() + " pcs]";
        history.add(new Transaction("STAFF", "Edited Item: " + oldSummary + " -> " + newSummary));
        saveInventory();
        saveHistory();
    }

    public String removeItem(int index) {
        String removedName = inventory.get(index).getName();
        inventory.remove(index);
        history.add(new Transaction("STAFF", "Removed Item: " + removedName));
        saveInventory();
        saveHistory();
        return removedName;
    }

    public boolean releaseSupply(int index, int qty, RequesterDetails requester) {
        Item item = inventory.get(index);
        if (item.deductStock(qty)) {
            history.add(new Transaction("RELEASE", qty + " pcs of " + item.getName() + " -> Requested by: " + requester.getFormattedSummary()));
            saveInventory();
            saveHistory();
            return true;
        }
        return false;
    }

    public ArrayList<Item> getAvailableItems() {
        ArrayList<Item> available = new ArrayList<>();
        for (Item item : inventory) {
            if (item.getStock() > 0) {
                available.add(item);
            }
        }
        return available;
    }

    public ArrayList<Item> getLowOrOutOfStockItems() {
        ArrayList<Item> lowItems = new ArrayList<>();
        for (Item item : inventory) {
            if (item.getStock() <= 5) {
                lowItems.add(item);
            }
        }
        return lowItems;
    }

    public ArrayList<Item> searchItems(String keyword) {
        ArrayList<Item> results = new ArrayList<>();
        String q = keyword.toLowerCase().trim();
        for (Item item : inventory) {
            if (item.getName().toLowerCase().contains(q) ||
                item.getCategory().toLowerCase().contains(q)) {
                results.add(item);
            }
        }
        return results;
    }

    private void saveInventory() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(INVENTORY_FILE))) {
            for (Item item : inventory) {
                writer.println(item.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save inventory file.");
        }
    }

    private void loadInventory() {
        File file = new File(INVENTORY_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Item item = Item.fromFileString(line);
                if (item != null) inventory.add(item);
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load inventory file.");
        }
    }

    private void saveHistory() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HISTORY_FILE))) {
            for (Transaction t : history) {
                writer.println(t.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not save history file.");
        }
    }

    private void loadHistory() {
        File file = new File(HISTORY_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Transaction t = Transaction.fromFileString(line);
                if (t != null) history.add(t);
            }
        } catch (IOException e) {
            System.out.println("Warning: Could not load history file.");
        }
    }
}
