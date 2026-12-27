// Justina Asiedu

// 22471287

// q1-encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // 1. Create two MoMo wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Kwame Odeifour",
                "0241234567",
                "1234"
        );

        MoMoWallet wallet2 = new MoMoWallet(
                "Eugene Kojo",
                "0546493027",
                "5678"
        );

        System.out.println("===== MOMO WALLET TESTING =====\n");

        // 2. Test a valid deposit

        System.out.println("1. Valid Deposit:");
        System.out.println("Deposit GHS 10000: "
                + wallet1.deposit(10000));

        // 3. Test an invalid deposit

        System.out.println("\n2. Invalid Deposit:");
        System.out.println("Deposit GHS -100: "
                + wallet1.deposit(-100));

        // Transfer wallet2 some money

        wallet2.deposit(500);

        // 4. Test withdrawal with wrong PIN

        System.out.println("\n3. Withdrawal with Wrong PIN:");
        System.out.println("Withdraw GHS 500 with wrong PIN: "
                + wallet1.withdraw(500, "9999"));

        // 5. Test successful withdrawal

        System.out.println("\n4. Successful Withdrawal:");
        System.out.println("Withdraw GHS 1000: "
                + wallet1.withdraw(1000, "1234"));

        // 6. Test transfer between wallets

        System.out.println("\n5. Transfer Between Wallets:");
        System.out.println("Transfer GHS 1500 to Ama: "
                + wallet1.transfer(wallet2, 1500, "1234"));

        // 7. Test withdrawal larger than balance

        System.out.println("\n6. Withdrawal Larger Than Balance:");
        System.out.println("Withdraw GHS 20000: "
                + wallet1.withdraw(20000, "1234"));

        // 8. Test withdrawal that breaks daily limit

        System.out.println("\n7. Withdrawal Exceeding Daily Limit:");
        System.out.println("Withdraw GHS 3000: "
                + wallet1.withdraw(3000, "1234"));

        // 9. Test PIN change

        System.out.println("\n8. Change PIN:");
        System.out.println("Change PIN from 1234 to 4321: "
                + wallet1.changePin("1234", "4321"));

        // Verify the new PIN works

        System.out.println("Withdraw GHS 100 with new PIN: "
                + wallet1.withdraw(100, "4321"));

        // 10. Test invalid phone number

        System.out.println("\n9. Invalid Phone Number:");

        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "John Doe",
                    "1234567890",
                    "1111"
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // 11. Print both wallets at the end

        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println("Wallet 1: " + wallet1);
        System.out.println("Wallet 2: " + wallet2);

        System.out.println("\n===== TESTING COMPLETED =====");
    }
}
