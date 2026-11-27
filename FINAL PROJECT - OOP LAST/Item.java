public class Item {
    private String name;
    private String category;
    private int stock;

    public Item(String name, String category, int stock) {
        this.name = name;
        this.category = category;
        this.stock = Math.max(0, stock);
    }

    // Encapsulation: Getters and Controlled Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category != null && !category.trim().isEmpty()) {
            this.category = category.trim();
        } else {
            this.category = "General";
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public void addStock(int amount) {
        if (amount > 0) {
            this.stock += amount;
        }
    }

    public boolean deductStock(int amount) {
        if (amount > 0 && amount <= this.stock) {
            this.stock -= amount;
            return true;
        }
        return false;
    }

    public String getStatus() {
        if (stock == 0) return "OUT OF STOCK";
        if (stock <= 5) return "LOW STOCK";
        return "AVAILABLE";
    }

    // File Handling format
    public String toFileString() {
        String safeName = name.replace("|", "-");
        String safeCategory = category.replace("|", "-");
        return safeName + "|" + safeCategory + "|" + stock;
    }

    public static Item fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 3) {
            try {
                return new Item(parts[0], parts[1], Integer.parseInt(parts[2]));
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
}
