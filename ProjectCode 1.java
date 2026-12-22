
import java.util.*;

class Transaction {
    String id, sender, receiver;
    double amount;

    Transaction(String id, String sender,
                String receiver, double amount) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
    }
}

public class SafePay {
    public static void main(String[] args) {

        Transaction[] t = {
            new Transaction("T101", "Ravi", "Priya", 500),
            new Transaction("T102", "Ravi", "Kiran", 12000),
            new Transaction("T103", "Anu", "Rahul", 800),
            new Transaction("T102", "Ravi", "Priya", 500),
            new Transaction("T104", "Ravi", "Sita", 15000)
        };

        HashSet<String> ids = new HashSet<>();
        HashMap<String, Integer> senders = new HashMap<>();

        System.out.println("SafePay UPI Fraud Monitor");
        System.out.println("------------------------");

        for (Transaction x : t) {

            if (!ids.add(x.id)) {
                System.out.println(
                    "Duplicate Transaction ID: " + x.id);
            }

            if (x.amount > 10000) {
                System.out.println(
                    "High Value Transaction: " + x.id);
            }

            senders.put(x.sender,
                senders.getOrDefault(x.sender, 0) + 1);
        }

        for (String sender : senders.keySet()) {
            if (senders.get(sender) > 2) {
                System.out.println(
                    "Suspicious Repeated Sender: " + sender);
            }
        }

        System.out.println("------------------------");
        System.out.println("Monitoring Completed");
    }
}
