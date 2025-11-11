
public class CheckingAccount extends BankAccount {
	private final double FEE = 0.15;
	
	public CheckingAccount(String name, double amount) {
		super(name,amount);
		String accountNumber = super.getAccountNumber()+"-10";
		super.setAccountNumber(accountNumber);
	}
	
	@Override
	public boolean withdraw(double amount) {
		double newAmount = amount +FEE;
		boolean result = super.withdraw(newAmount);
        return result;
	}
}
