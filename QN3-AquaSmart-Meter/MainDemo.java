public class MainDemo {
    public static void main(String[] args) {
        System.out.println("=== AquaSmart Smart Meter Demo ===\n");
        
        // 1. Create the logger instance
        ConsumptionLog logger = new ConsumptionLog();
        
        // 2. Create meter with the logger
        SmartMeter meter = new SmartMeter("KIS001", 500.0, logger);
        
        System.out.println("Meter ID: " + meter.getMeterId());
        
        // Normal consumption
        System.out.println("\n--- Consuming 2 litres ---");
        meter.recordConsumption(2);
        
        // Exhaust credit
        System.out.println("\n--- Consuming 8 litres ---");
        meter.recordConsumption(8);
        
        // 3. Display the logs to verify captured events
        logger.displayLog();
        
        System.out.println("\n=== End of Demo ===");
    }
}