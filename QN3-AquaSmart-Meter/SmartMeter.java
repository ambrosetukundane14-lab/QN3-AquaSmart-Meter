public class SmartMeter {
    private final String meterId;
    private double creditBalance;
    private boolean valveOpen;
    private ConsumptionLog log; // New dependency

    public SmartMeter(String meterId, double openingCredit, ConsumptionLog log) {
        this.meterId = meterId;
        this.creditBalance = openingCredit;
        this.valveOpen = true;
        this.log = log; // Initialize logger
    }

    public boolean recordConsumption(double litres) {
        if (!valveOpen) {
            return false;
        }
        
        double cost = litres * 50.0;
        
        if (creditBalance - cost < 0) {
            creditBalance = 0;
            valveOpen = false;
            return false;
        } else {
            creditBalance -= cost;
            // Automatically log the entry
            log.addEntry(meterId, litres, cost, creditBalance);
            return true;
        }
    }

    // Getter methods for testing and other interactions
    public String getMeterId() { return meterId; }
    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
    public void loadToken(double amount) {
        this.creditBalance += amount;
        if (this.creditBalance > 0) this.valveOpen = true;
    }
}