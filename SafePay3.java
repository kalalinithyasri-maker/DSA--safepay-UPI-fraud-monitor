
class Transaction {
    String id, sender, receiver;
    double amount;
    String time;

    Transaction(String id, String sender, String receiver,
                double amount, String time) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.time = time;
    }

    void display() {
        System.out.println(id + " | " + sender + " -> " + receiver
                + " | Rs." + amount + " | " + time);
    }
}

public class SafePay {

    static final double LIMIT = 10000;

    // Module 1: O(n) high amount detection
    static void checkHighAmount(Transaction[] t) {
        System.out.println("\nHigh Amount Alerts:");

        for (Transaction x : t) {
            if (x.amount > LIMIT) {
                System.out.println("Alert: " + x.id
                        + " Amount Rs." + x.amount);
            }
        }
    }

    // Module 1: Brute-force duplicate ID detection O(n^2)
    static void checkDuplicateIDs(Transaction[] t) {
        System.out.println("\nDuplicate ID Alerts:");

        for (int i = 0; i < t.length; i++) {
            for (int j = i + 1; j < t.length; j++) {
                if (t[i].id.equals(t[j].id)) {
                    System.out.println("Duplicate ID: " + t[i].id);
                }
            }
        }
    }

    // Module 2: Recursive traversal O(n)
    static void displayRecursive(Transaction[] t, int index) {
        if (index == t.length)
            return;

        t[index].display();
        displayRecursive(t, index + 1);
    }

    // Module 3: Array-based repeated sender detection O(n^2)
    static void checkRepeatedSender(Transaction[] t) {
        System.out.println("\nRepeated Sender Alerts:");

        for (int i = 0; i < t.length; i++) {
            int count = 0;

            for (int j = 0; j < t.length; j++) {
                if (t[i].sender.equals(t[j].sender)) {
                    count++;
                }
            }

            if (count >= 3) {
                System.out.println("Review Sender: "
                        + t[i].sender + " (" + count
                        + " transactions)");
            }
        }
    }

    public static void main(String[] args) {

        Transaction[] records = {
            new Transaction("TX101", "Asha", "Ravi", 1500, "09:10"),
            new Transaction("TX102", "Asha", "Maya", 12000, "09:12"),
            new Transaction("TX103", "Kiran", "Ravi", 800, "09:15"),
            new Transaction("TX102", "Asha", "Dev", 700, "09:18"),
            new Transaction("TX105", "Asha", "Maya", 2200, "09:20")
        };

        System.out.println("=== SafePay: UPI Fraud Monitor ===");

        System.out.println("\nAll Transactions:");
        displayRecursive(records, 0);

        checkHighAmount(records);
        checkDuplicateIDs(records);
        checkRepeatedSender(records);

        System.out.println("\nAlerts indicate unusual patterns,");
        System.out.println("not confirmed fraud.");
    }
}
