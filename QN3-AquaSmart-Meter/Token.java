public class Token {
    private String tokenCode;
    private double amount;
    private boolean isUsed;

    public Token(String tokenCode, double amount) {
        this.tokenCode = tokenCode;
        this.amount = amount;
        this.isUsed = false;
    }

    public void markUsed() { isUsed = true; }
    public String getTokenCode() { return tokenCode; }
    public double getAmount() { return amount; }
    public boolean isUsed() { return isUsed; }
}