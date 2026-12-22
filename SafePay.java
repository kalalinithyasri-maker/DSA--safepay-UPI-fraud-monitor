
class Transaction {
    String transactionId;
    String sender;
    String receiver;
    double amount;

    Transaction(String id, String s, String r, double a) {
        transactionId = id;
        sender = s;
        receiver = r;
        amount = a;
    }
}

public class SafePay {

    static double LIMIT = 10000;

    // Module 1: Searching for duplicate transaction IDs
    static boolean isDuplicate(Transaction[] t, int index) {
        for (int i = 0; i < index; i++) {
            if (t[i].transactionId.equals(t[index].transactionId)) {
                return true;
            }
        }
        return false;
    }

    // Module 2: Recursive transaction monitoring
    static void monitor(Transaction[] t, int index) {

        // Base case
        if (index == t.length) {
            return;
        }

        System.out.println("\nTransaction ID: " + t[index].transactionId);
        System.out.println("Sender: " + t[index].sender);
        System.out.println("Receiver: " + t[index].receiver);
        System.out.println("Amount: Rs." + t[index].amount);

        // Fraud monitoring conditions
        if (isDuplicate(t, index)) {
            System.out.println("ALERT: Duplicate Transaction ID!");
        }
        else if (t[index].amount > LIMIT) {
            System.out.println("ALERT: High Value Transaction!");
        }
        else {
            System.out.println("Status: Normal Transaction");
        }

        // Recursive case
        monitor(t, index + 1);
    }

    // Recursive sum of transaction amounts
    static double totalAmount(Transaction[] t, int n) {

        // Base case
        if (n == 0) {
            return 0;
        }

        // Recursive case
        return t[n - 1].amount + totalAmount(t, n - 1);
    }

    public static void main(String[] args) {

        Transaction[] transactions = {
            new Transaction("UPI101", "Ravi", "Kiran", 2500),
            new Transaction("UPI102", "Sita", "Ram", 15000),
            new Transaction("UPI103", "Arun", "Mohan", 4000),
            new Transaction("UPI102", "Hari", "Raju", 3000),
            new Transaction("UPI105", "Priya", "Anu", 7000)
        };

        System.out.println("===== SafePay UPI Fraud Monitor =====");

        monitor(transactions, 0);

        System.out.println("\nTotal Transactions: " + transactions.length);
        System.out.println("Total Transaction Amount: Rs."
                + totalAmount(transactions, transactions.length));
    }
}
