public class Customer {
    private String customerId;
    private String name;
    private String phoneNumber;
    private SmartMeter meter;

    public Customer(String customerId, String name, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public void assignMeter(SmartMeter meter) {
        this.meter = meter;
    }

    public SmartMeter getMeter() { return meter; }
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
}