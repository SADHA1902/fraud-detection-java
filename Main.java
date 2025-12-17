import java.util.*;

public class Main {

    static class Transaction {
        double amount;
        int label;

        Transaction(double amount, int label) {
            this.amount = amount;
            this.label = label;
        }
    }

    static int predict(double amount) {
        int votes = 0;
        if (amount > 2000) votes++;
        if (amount > 1500) votes++;
        if (amount > 1000) votes++;
        return (votes >= 2) ? 1 : 0;
    }

    public static void main(String[] args) {

        List<Transaction> data = new ArrayList<>();
        data.add(new Transaction(500, 0));
        data.add(new Transaction(1200, 1));
        data.add(new Transaction(300, 0));
        data.add(new Transaction(2500, 1));
        data.add(new Transaction(800, 0));
        data.add(new Transaction(1700, 1));

        int correct = 0;

        for (Transaction t : data) {
            int prediction = predict(t.amount);
            if (prediction == t.label)
                correct++;
        }

        double accuracy = (double) correct / data.size() * 100;

        System.out.println("Total Transactions: " + data.size());
        System.out.println("Accuracy: " + accuracy + "%");

        double testAmount = 1800;
        System.out.println("Test Amount: " + testAmount);
        System.out.println("Prediction: " +
                (predict(testAmount) == 1 ? "Fraud" : "Legit"));
    }
}
