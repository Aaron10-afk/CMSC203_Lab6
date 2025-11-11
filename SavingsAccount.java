
public class SavingsAccount extends BankAccount {

    private double rate = 0.025; 
    private int savingsNumber = 0;
    private String accountNumber;

    public SavingsAccount(String name, double balance) {
        super(name, balance);
        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
    }

    public SavingsAccount(SavingsAccount originalAccount, double balance) {
        super(originalAccount, balance);
        this.savingsNumber = originalAccount.savingsNumber + 1;
        this.accountNumber = super.getAccountNumber() + "-" + this.savingsNumber;
    }

    public void postInterest() {
        double monthlyInterest = getBalance() * (rate / 12);
        deposit(monthlyInterest);
    }

    @Override
    public String getAccountNumber() {
        return accountNumber;
    }
}
