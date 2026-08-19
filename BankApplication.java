import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Receive account information
        String bankName = scan.nextLine();
        int userId = scan.nextInt();
        scan.nextLine(); // Consume pending newline after nextInt()
        String userName = scan.nextLine();
        long accountNumber = scan.nextLong();
        scan.nextLine(); // Consume pending newline after nextLong()
        String accountType = scan.nextLine();
        double openingBalance = scan.nextDouble();
        Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, openingBalance);
        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();
        String accountSummary = bank.createAccountSummary();
        System.out.println(accountSummary);
        double minBalance = scan.nextDouble();
        boolean isMinBalanceMaintained = bank.hasMinimumBalance(minBalance);

        if (isMinBalanceMaintained) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }   
        String bankname=scan.nextLine();

        }

        scan.close();
    }

}