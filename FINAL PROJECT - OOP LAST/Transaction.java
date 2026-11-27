import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String timestamp;
    private String type;
    private String details;

    public Transaction(String type, String details) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
        this.type = type;
        this.details = details;
    }

    public Transaction(String timestamp, String type, String details) {
        this.timestamp = timestamp;
        this.type = type;
        this.details = details;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getType() {
        return type;
    }

    public String getDetails() {
        return details;
    }

    public String getFormattedRecord() {
        return "[" + timestamp + "] [" + type + "] " + details;
    }

    public String toFileString() {
        return timestamp + "|" + type + "|" + details.replace("|", "-");
    }

    public static Transaction fromFileString(String line) {
        String[] parts = line.split("\\|", 3);
        if (parts.length == 3) {
            return new Transaction(parts[0], parts[1], parts[2]);
        }
        return null;
    }
}
