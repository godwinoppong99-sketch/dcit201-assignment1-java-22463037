// Name: Godwin Oppong | Student ID: 22463037 | Question 1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    // Keep the wallet information private so other classes cannot change it directly.
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // A valid phone number has 10 digits and starts with 0.
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }

        // A valid PIN contains exactly 4 digits.
        if (!isFourDigits(pin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0.0) {
            return false;
        }

        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        // Check the PIN, amount, balance and daily limit before changing anything.
        if (!pin.equals(enteredPin) || !Double.isFinite(amount) || amount <= 0.0
                || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {
        // Do not allow a transfer when there is no receiver or the receiver is this wallet.
        if (to == null || to == this) {
            return false;
        }

        // Use withdraw() so the PIN and daily limit rules are checked too.
        if (!withdraw(amount, enteredPin)) {
            return false;
        }

        // Add the money to the receiver after the withdrawal succeeds.
        if (!to.deposit(amount)) {
            // Restore the sender's balance if the receiver cannot accept the amount.
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isFourDigits(newPin)) {
            return false;
        }

        pin = newPin;
        return true;
    }

    private static boolean isFourDigits(String value) {
        return value != null && value.matches("\\d{4}");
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
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
