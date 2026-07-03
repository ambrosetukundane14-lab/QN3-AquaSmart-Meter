import java.util.ArrayList;
import java.util.List;

public class ConsumptionLog {
    private List<String> logEntries;

    public ConsumptionLog() {
        logEntries = new ArrayList<>();
    }

    public void addEntry(String meterId, double litres, double cost, double balance) {
        String entry = String.format("Meter: %s, Litres: %.2f, Cost: UGX %.2f, Balance: UGX %.2f",
            meterId, litres, cost, balance);
        logEntries.add(entry);
    }

    public void displayLog() {
        System.out.println("\n=== Consumption Log ===");
        for (String entry : logEntries) {
            System.out.println(entry);
        }
    }
}