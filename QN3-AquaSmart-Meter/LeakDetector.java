public class LeakDetector {
    private double thresholdLitresPerHour;
    private double currentHourlyConsumption;

    public LeakDetector(double thresholdLitresPerHour) {
        this.thresholdLitresPerHour = thresholdLitresPerHour;
        this.currentHourlyConsumption = 0;
    }

    public void recordConsumption(double litres) {
        currentHourlyConsumption += litres;
        if (currentHourlyConsumption > thresholdLitresPerHour) {
            System.out.println("ALERT: Possible leak detected! Consumption: " + 
 currentHourlyConsumption + " litres/hour");
        }
    }

    public void reset() {
        currentHourlyConsumption = 0;
    }

    public double getCurrentHourlyConsumption() { return currentHourlyConsumption; }
}