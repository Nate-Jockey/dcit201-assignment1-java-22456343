public class WalletTest {
    public static void main(String[] args) {

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kojo Mensah", "0559876543", "5678");

        System.out.println("\n1. VALID DEPOSIT");
        wallet1.deposit(6000);

        System.out.println("\n2. INVALID DEPOSIT");
        wallet1.deposit(-500);
        
        System.out.println("\n3. WRONG PIN WITHDRAWAL");
        wallet1.withdraw(500, "0000");

        System.out.println("\n4. SUCCESSFUL WITHDRAWAL");
        wallet1.withdraw(1000, "1234");

        System.out.println("\n5. TRANSFER");
        wallet1.transfer(wallet2, 500, "1234");

        System.out.println("\n6. INSUFFICIENT BALANCE");
        wallet1.withdraw(10000, "1234");

        System.out.println("\n7. DAILY LIMIT TEST");
        wallet1.withdraw(4000, "1234");

        System.out.println("\n8. PIN CHANGE");
        wallet1.changePin("1234", "4321");

        System.out.println("\n9. INVALID PHONE NUMBER");

        try {
            MoMoWallet wallet3 =
                    new MoMoWallet("Kwame", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Wallet creation failed: " + e.getMessage());
        }

        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Wallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
