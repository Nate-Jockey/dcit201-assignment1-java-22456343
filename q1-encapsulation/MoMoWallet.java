public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException(
                    "Phone number must be 10 digits starting with 0.");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException(
                    "PIN must contain exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return false;
        }

        balance += amount;
        transactionCount++;

        System.out.println("Deposit successful.");
        return true;
    }

    public boolean withdraw(double amount, String pin) {

        if (this.pin == null || !this.pin.equals(pin)) {
            System.out.println("Incorrect PIN.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        System.out.println("Withdrawal successful.");
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            System.out.println("Invalid receiver.");
            return false;
        }

        if (withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }

        return false;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            System.out.println("Incorrect old PIN.");
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            System.out.println("New PIN must contain exactly 4 digits.");
            return false;
        }

        this.pin = newPin;

        System.out.println("PIN changed successfully.");
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }            
}
