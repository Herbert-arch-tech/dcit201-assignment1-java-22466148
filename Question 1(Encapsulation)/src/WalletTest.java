// Name: Asiedu Herbert Kweku   ID: 22466148    Q1


public class WalletTest {
    public static void main(String[] args) {
       MomoWallet ama = new MomoWallet("Ama Mensah", "0241234567", "1234");
        MomoWallet kofi = new MomoWallet("Kofi Boateng", "0209876543", "5678");

        // Deposits
        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));

        // Withdrawals
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal of 500: " + ama.withdraw(500, "1234"));

        // Transfer (balance is 6500 afterwards, 1500 used of the daily limit)
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));

        // Failures
        System.out.println("Withdraw more than balance: " + ama.withdraw(20000, "1234"));
        System.out.println("Withdraw past daily limit: " + ama.withdraw(4000, "1234"));

        // PIN change
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw with old PIN: " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(100, "4321"));

        // Invalid phone number
        try {
            new MomoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("Invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Final state
        System.out.println(ama);
        System.out.println(kofi);
    }
}
