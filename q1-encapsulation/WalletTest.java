// Name: Godwin Oppong | Student ID: 22463037 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "9876");

        // Try deposits and withdrawals with both correct and incorrect values.
        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(7000, "1234"));
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("PIN changed: " + ama.changePin("1234", "2468"));

        // The constructor throws an exception for an invalid phone number.
        try {
            new MoMoWallet("Invalid", "2412345678", "1111");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone caught: " + exception.getMessage());
        }

        // Print the wallets so their final balances can be checked.
        System.out.println(ama);
        System.out.println(kojo);
    }
}
