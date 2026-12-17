
import java.util.ArrayList;

class Transaction {

    private ArrayList<String> history = new ArrayList<>();

    public void addTransaction(String details) {
        history.add(details);
    }

    public void showHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (history.isEmpty()) {
            System.out.println("No Transactions Yet!");
        }

        for (String item : history) {
            System.out.println(item);
        }
    }
}
