public class SmartMeterEnhanced {
    private final String meterId;
    private double creditBalance;
    private boolean valveOpen;
    private LeakDetector leakDetector;

    public SmartMeterEnhanced(String meterId, double openingCredit, LeakDetector leakDetector) {
        this.meterId = meterId;
        this.creditBalance = openingCredit;
        this.valveOpen = true;
        this.leakDetector = leakDetector;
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
            leakDetector.recordConsumption(litres);
            return true;
        }
    }

    public double loadToken(double amount) {
        creditBalance += amount;
        if (!valveOpen) {
            valveOpen = true;
        }
        return creditBalance;
    }

    public String getMeterId() { return meterId; }
    public double getCreditBalance() { return creditBalance; }
    public boolean isValveOpen() { return valveOpen; }
}