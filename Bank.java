public class Bank {
    private String bankName;
    private int userId;
    private String userName;
    private long accountNumber;
    private String accountType;
    private double balance;

    public Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double openingBalance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = openingBalance;
    }

    public void displayBankDetails() {
        System.out.println("Bank Name: " + bankName);
    }

    public void displayUserDetails() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

    public String createAccountSummary() {
        return "Account Summary: " + userName + " (" + accountNumber + ") - Balance: " + balance;
    }

    public boolean hasMinimumBalance(double minBalance) {
        return this.balance >= minBalance;
    }
    boolean deposit(double amount){
        if(amount>0){
        balance+=amount;
            return true;
        }else{
            return false;
        }
    }
    boolean withdraw(double amount){
        if (amount >0 && balance>=amount){
            balance-=amount;
            return true;
        }else{
            return false;
        }
    }
    double checkBalance(){
        return balance;
    }
    
}