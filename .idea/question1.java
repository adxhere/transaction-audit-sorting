import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp; // format HH:mm

    public Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ": fee=" + fee + ", ts=" + timestamp;
    }
}

public class TransactionAudit {

    // 🔹 Bubble Sort (Stable) – Sort by Fee
    public static void bubbleSortByFee(List<Transaction> list) {
        int n = list.size();
        boolean swapped;
        int passes = 0, swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    // swap
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);

                    swapped = true;
                    swaps++;
                }
            }

            // Early termination
            if (!swapped) break;
        }

        System.out.println("Bubble Sort -> Passes: " + passes + ", Swaps: " + swaps);
    }

    // 🔹 Insertion Sort (Stable) – Sort by Fee + Timestamp
    public static void insertionSortByFeeAndTime(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (list.get(j).fee > key.fee ||
                    (list.get(j).fee == key.fee &&
                     list.get(j).timestamp.compareTo(key.timestamp) > 0))) {

                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }
    }

    // 🔹 High-fee Outliers (> 50)
    public static List<Transaction> findHighFeeOutliers(List<Transaction> list) {
        List<Transaction> outliers = new ArrayList<>();

        for (Transaction t : list) {
            if (t.fee > 50) {
                outliers.add(t);
            }
        }
        return outliers;
    }

    // 🔹 Utility Print
    public static void printList(List<Transaction> list) {
        for (Transaction t : list) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        // 🔸 Bubble Sort (Small batch ≤100)
        List<Transaction> bubbleList = new ArrayList<>(transactions);
        bubbleSortByFee(bubbleList);
        System.out.println("\nSorted by Fee (Bubble Sort):");
        printList(bubbleList);

        // 🔸 Insertion Sort (Medium batch)
        List<Transaction> insertionList = new ArrayList<>(transactions);
        insertionSortByFeeAndTime(insertionList);
        System.out.println("\nSorted by Fee + Timestamp (Insertion Sort):");
        printList(insertionList);

        // 🔸 Outliers
        List<Transaction> outliers = findHighFeeOutliers(transactions);
        System.out.println("\nHigh Fee Outliers (>50):");
        if (outliers.isEmpty()) {
            System.out.println("None");
        } else {
            printList(outliers);
        }
    }
}